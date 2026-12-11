# Print External API

REST API responsible for sending documents to local or remote printers.

The project was developed using Java and Spring Boot, allowing external systems to perform printing through HTTP calls in a secure, decoupled, and operating system-independent manner.

---

# Overview

The application receives Base64-encoded documents through HTTP requests, temporarily stores the file on the server, and forwards the document for printing using the host operating system.

In Linux environments, printing is performed through the `lp` command provided by the CUPS service.

## Architecture Flow

```text
Client System
        │
        ▼
Spring Boot API
        │
        ▼
Docker Container
        │
        ▼
Linux Host
        │
        ▼
CUPS (Common Unix Printing System)
        │
        ▼
Printer
```

## Processing Flow

1. The client system sends an HTTP request containing the document in Base64 format.
2. The API validates the received request.
3. The document is decoded.
4. The file is temporarily stored on the server.
5. The appropriate print provider is selected.
6. The document is sent for printing.
7. The temporary file is removed after processing.

---

# Technologies Used

* Java 25
* Spring Boot 3.x
* Spring Security
* JWT Authentication
* Spring Data JPA
* Mapstruct
* PostgreSQL
* Flyway
* Swagger / OpenAPI
* Docker
* Maven

---

# Main Features

* JWT-based authentication.
* Role-based access control.
* Sending documents in Base64 format.
* Printing in Windows and Linux environments.
* Support for multiple print providers.
* User and permission persistence.
* Automatic database versioning.
* Automatic API documentation through Swagger.

---

# Architecture

The project uses the **Provider Pattern** to abstract implementation differences between operating systems.

```text
ProviderFactory
        │
        ├── WindowsPrintProvider
        │
        └── LinuxPrintProvider
```

The implementation used is defined through the property:

```properties
print.provider=windows
```

or

```properties
print.provider=linux
```

This approach allows the application to run on different platforms without changes to the business code.

---

# Requirements

## Development

* JDK 25
* Maven 3.9+
* Docker Desktop
* PostgreSQL (optional when running through Docker)

## Production

* Linux Ubuntu Server 24.04+
* Docker
* Docker Compose

---

# Cloning the Project

```bash
git clone https://github.com/your-username/print-external.git

cd print-external
```

---

# Database

The application uses PostgreSQL as its primary database.

Example using Docker:

```bash
docker run -d \
  --name print-external-db \
  -p 5432:5432 \
  -e POSTGRES_DB=print_external \
  -e POSTGRES_USER=print_external \
  -e POSTGRES_PASSWORD=print_external \
  postgres:17
```

---

# Available Profiles

```text
| Profile | Description                 |
| ------- | --------------------------- |
| local   | Development environment     |
| prod    | Production environment      |
```

Example:

```bash
-Dspring.profiles.active=local
```

or

```bash
-Dspring.profiles.active=prod
```

---

# Running Locally

Compile:

```bash
mvn clean install
```

Run:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

---

# Database Versioning

The project uses Flyway for schema management and versioning.

All migrations must be created in:

```text
src/main/resources/db/migration
```

Example:

```text
V1__create_security_tables.sql
V2__insert_default_roles.sql
V3__insert_admin_user.sql
```

Migrations are executed automatically during application startup.

---

# Initial User

On the first execution of the application, the default administrative user will be automatically created:

```text
| Login | Password |
| ----- | -------- |
| admin | admin123 |
```

> It is recommended to change the password immediately after installation.

---

# Security

## Authentication

Authentication is performed through the endpoint:

```http
POST /auth/login
```

Example:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Response:

```json
{
  "access_token": "jwt-token"
}
```

All protected requests must send:

```http
Authorization: Bearer {token}
```

---

# Access Control

The following roles are currently available:

```text
| Role       |
| ---------- |
| ROLE_ADMIN |
| ROLE_USER  |
```

Example:

```text
/v1/print
```

Access allowed only for:

```text
ROLE_ADMIN
```

---

# API Documentation

After starting the application:

## Swagger UI

```text
http://localhost:8090/swagger-ui/index.html
```

## OpenAPI

```text
http://localhost:8090/v3/api-docs
```

---

# Project Structure

```text
src
├── config
├── controller
├── dto
├── entity
├── enums
├── exception
├── handler
├── provider
├── repository
├── security
├── service
├── util
└── resources
    └── db
        └── migration
```

---

# Build

Generate artifact:

```bash
mvn clean package
```

Generated artifact:

```text
target/print-external-0.0.1-SNAPSHOT.jar
```

Run:

```bash
java -jar print-external-0.0.1-SNAPSHOT.jar \
--spring.profiles.active=prod
```

---

# Server Requirements

## Operating System

Recommended:

```text
Ubuntu Server 24.04 LTS
```

## Required Packages

Install:

```bash
sudo apt update

sudo apt install -y \
cups \
cups-client \
avahi-daemon \
printer-driver-brlaser
```

Check whether the service is active:

```bash
sudo systemctl status cups
```

Expected result:

```text
active (running)
```

---

# Printer Configuration

## Prerequisites

The printer must:

* Be powered on.
* Be connected to the network.
* Have a fixed IP address or DHCP reservation.

Example:

```text
Model: Brother DCP-T530DW
IP: 10.10.10.31
```

---

## Discover available printers

```bash
lpinfo -v
```

Example:

```text
network ipps://Brother DCP-T530DW._ipps._tcp.local/
```

---

## Add printer

Example:

```bash
sudo lpadmin \
-p Brother_DCP_T530DW \
-E \
-v ipps://BRW4845E6B4D03C.local:443/ipp/print \
-m everywhere
```

---

## Set default printer

```bash
sudo lpoptions -d Brother_DCP_T530DW
```

Check:

```bash
lpstat -d
```

Expected result:

```text
system default destination: Brother_DCP_T530DW
```

---

## Manual print test

Create a test file:

```bash
echo "Print test" > /tmp/test.txt
```

Send to printer:

```bash
lp /tmp/test.txt
```

---

## Query printer supported options

```bash
lpoptions -p Brother_DCP_T530DW -l
```

Example:

```text
PageSize
InputSlot
MediaType
ColorModel
cupsPrintQuality
Duplex
OutputBin
```

---

# Recommended Server Structure

```text
/var/lib/docker/desenv_api
    └── print-external
        ├── Dockerfile
        └── print-external-0.0.1-SNAPSHOT.jar
```

---

# Dockerfile

```dockerfile
FROM eclipse-temurin:25-jre

RUN apt-get update && \
    apt-get install -y cups-client && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY print-external-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
```

---

# Docker Image Build

Enter the directory:

```bash
cd /var/lib/docker/desenv_api/print-external
```

Build the image:

```bash
docker build -t print-external:1.0 .
```

---

# Container Execution

> **IMPORTANT**
>
> The container must use the host network in order to access the CUPS service installed on the operating system.

Run:

```bash
docker run -d \
--name print-external \
--restart unless-stopped \
--network host \
print-external:1.0
```

---

# Post-Deployment Validations

Check container:

```bash
docker ps
```

Check logs:

```bash
docker logs print-external
```

Check health endpoint:

```bash
curl http://localhost:8090/isAlive
```

Example response:

```json
{
  "success": true,
  "data": "2026-06-23T01:28:00"
}
```

Check printer access:

```bash
docker exec -it print-external lpstat -p
```

Expected result:

```text
printer Brother_DCP_T530DW is idle
```

Check LP command:

```bash
docker exec -it print-external which lp
```

Expected result:

```text
/usr/bin/lp
```

---

# UML and Architecture Diagrams

## Component Diagram

```text
Client System -> REST Controllers -> Services -> Print Providers -> CUPS/OS -> Printer
                                         |
                                         v
                                   Repositories -> PostgreSQL
```

## Simplified UML Diagram

```text
ImpressaoController -> ImpressaoService -> PrintProvider
PrintProvider <|-- LinuxPrintProvider
PrintProvider <|-- WindowsPrintProvider
User <--> Role
```

## Print Sequence

```text
Client -> Controller -> Service -> ProviderFactory
        -> Provider -> Operating System -> Printer
```

# Roadmap

* [x] JWT Authentication
* [x] Role Based Authorization
* [x] PostgreSQL
* [x] Flyway
* [x] Rate Limiting
* [x] i18n
* [ ] User Registration
* [ ] Refresh Token
* [ ] Auditing
* [ ] Structured Logs
* [ ] Observability
* [ ] LDAP Integration
* [ ] Prometheus Metrics
* [ ] Official Docker Image

---

# License

This project is licensed under the MIT License.
