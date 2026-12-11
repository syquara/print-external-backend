# Print External API

API REST responsável pelo envio de documentos para impressão em impressoras locais ou remotas.

O projeto foi desenvolvido utilizando Java e Spring Boot, permitindo que sistemas externos realizem impressões através de chamadas HTTP de forma segura, desacoplada e independente do sistema operacional.

---

# Visão Geral

A aplicação recebe documentos codificados em Base64 através de requisições HTTP, grava temporariamente o arquivo no servidor e encaminha o documento para impressão utilizando o sistema operacional hospedeiro.

Em ambientes Linux, a impressão é realizada através do comando `lp` disponibilizado pelo serviço CUPS.

## Fluxo da Arquitetura

```text
Sistema Cliente
        │
        ▼
Spring Boot API
        │
        ▼
Container Docker
        │
        ▼
Host Linux
        │
        ▼
CUPS (Common Unix Printing System)
        │
        ▼
Impressora
```

## Fluxo de Processamento

1. O sistema cliente envia uma requisição HTTP contendo o documento em Base64.
2. A API valida a requisição recebida.
3. O documento é decodificado.
4. O arquivo é gravado temporariamente no servidor.
5. O provider de impressão apropriado é selecionado.
6. O documento é enviado para impressão.
7. O arquivo temporário é removido após o processamento.

---

# Tecnologias Utilizadas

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

# Principais Funcionalidades

* Autenticação via JWT.
* Controle de acesso baseado em Roles.
* Envio de documentos em Base64.
* Impressão em ambientes Windows e Linux.
* Suporte a múltiplos providers de impressão.
* Persistência de usuários e permissões.
* Versionamento automático do banco de dados.
* Documentação automática da API através do Swagger.

---

# Arquitetura

O projeto utiliza o padrão **Provider Pattern** para abstrair as diferenças de implementação entre sistemas operacionais.

```text
ProviderFactory
        │
        ├── WindowsPrintProvider
        │
        └── LinuxPrintProvider
```

A implementação utilizada é definida através da propriedade:

```properties
print.provider=windows
```

ou

```properties
print.provider=linux
```

Essa abordagem permite executar a aplicação em diferentes plataformas sem alterações no código de negócio.

---

# Requisitos

## Desenvolvimento

* JDK 25
* Maven 3.9+
* Docker Desktop
* PostgreSQL (opcional quando executado via Docker)

## Produção

* Linux Ubuntu Server 24.04+
* Docker
* Docker Compose

---

# Clonando o Projeto

```bash
git clone https://github.com/seu-usuario/print-external.git

cd print-external
```

---

# Banco de Dados

A aplicação utiliza PostgreSQL como banco de dados principal.

Exemplo utilizando Docker:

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

# Profiles Disponíveis

```text
| Profile | Descrição                   |
| ------- | --------------------------- |
| local   | Ambiente de desenvolvimento |
| prod    | Ambiente produtivo          |
```

Exemplo:

```bash
-Dspring.profiles.active=local
```

ou

```bash
-Dspring.profiles.active=prod
```

---

# Executando Localmente

Compilar:

```bash
mvn clean install
```

Executar:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

---

# Versionamento do Banco de Dados

O projeto utiliza Flyway para gerenciamento e versionamento do schema.

Todas as migrations devem ser criadas em:

```text
src/main/resources/db/migration
```

Exemplo:

```text
V1__create_security_tables.sql
V2__insert_default_roles.sql
V3__insert_admin_user.sql
```

As migrations são executadas automaticamente durante a inicialização da aplicação.

---

# Usuário Inicial

Na primeira execução da aplicação será criado automaticamente o usuário administrativo padrão:

```text
| Login | Senha    |
| ----- | -------- |
| admin | admin123 |
```

> Recomenda-se alterar a senha imediatamente após a instalação.

---

# Segurança

## Autenticação

A autenticação é realizada através do endpoint:

```http
POST /auth/login
```

Exemplo:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Resposta:

```json
{
  "access_token": "jwt-token"
}
```

Todas as requisições protegidas devem enviar:

```http
Authorization: Bearer {token}
```

---

# Controle de Acesso

Atualmente estão disponíveis as seguintes roles:

```text
| Role       |
| ---------- |
| ROLE_ADMIN |
| ROLE_USER  |
```

Exemplo:

```text
/v1/print
```

Acesso permitido apenas para:

```text
ROLE_ADMIN
```

---

# Documentação da API

Após iniciar a aplicação:

## Swagger UI

```text
http://localhost:8090/swagger-ui/index.html
```

## OpenAPI

```text
http://localhost:8090/v3/api-docs
```

---

# Estrutura do Projeto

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

Gerar artefato:

```bash
mvn clean package
```

Artefato gerado:

```text
target/print-external-0.0.1-SNAPSHOT.jar
```

Executar:

```bash
java -jar print-external-0.0.1-SNAPSHOT.jar \
--spring.profiles.active=prod
```

---

# Requisitos do Servidor

## Sistema Operacional

Recomendado:

```text
Ubuntu Server 24.04 LTS
```

## Pacotes necessários

Instalar:

```bash
sudo apt update

sudo apt install -y \
cups \
cups-client \
avahi-daemon \
printer-driver-brlaser
```

Verificar se o serviço está ativo:

```bash
sudo systemctl status cups
```

Resultado esperado:

```text
active (running)
```

---

# Configuração da Impressora

## Pré-requisitos

A impressora deve:

* Estar ligada.
* Estar conectada na rede.
* Possuir IP fixo ou reserva DHCP.

Exemplo:

```text
Modelo: Brother DCP-T530DW
IP: 10.10.10.31
```

---

## Descobrir impressoras disponíveis

```bash
lpinfo -v
```

Exemplo:

```text
network ipps://Brother DCP-T530DW._ipps._tcp.local/
```

---

## Adicionar impressora

Exemplo:

```bash
sudo lpadmin \
-p Brother_DCP_T530DW \
-E \
-v ipps://BRW4845E6B4D03C.local:443/ipp/print \
-m everywhere
```

---

## Definir impressora padrão

```bash
sudo lpoptions -d Brother_DCP_T530DW
```

Verificar:

```bash
lpstat -d
```

Resultado esperado:

```text
system default destination: Brother_DCP_T530DW
```

---

## Teste manual de impressão

Criar arquivo de teste:

```bash
echo "Teste de impressão" > /tmp/test.txt
```

Enviar para impressão:

```bash
lp /tmp/test.txt
```

---

## Consultar opções suportadas pela impressora

```bash
lpoptions -p Brother_DCP_T530DW -l
```

Exemplo:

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

# Estrutura Recomendada no Servidor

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

# Construção da Imagem Docker

Entrar na pasta:

```bash
cd /var/lib/docker/desenv_api/print-external
```

Construir a imagem:

```bash
docker build -t print-external:1.0 .
```

---

# Execução do Container

> **IMPORTANTE**
>
> O container deve obrigatoriamente utilizar a rede do host para conseguir acessar o CUPS instalado no sistema operacional.

Executar:

```bash
docker run -d \
--name print-external \
--restart unless-stopped \
--network host \
print-external:1.0
```

---

# Validações Pós Deploy

Verificar container:

```bash
docker ps
```

Verificar logs:

```bash
docker logs print-external
```

Verificar endpoint de saúde:

```bash
curl http://localhost:8090/isAlive
```

Exemplo de retorno:

```json
{
  "success": true,
  "data": "2026-06-23T01:28:00"
}
```

Verificar acesso à impressora:

```bash
docker exec -it print-external lpstat -p
```

Resultado esperado:

```text
printer Brother_DCP_T530DW is idle
```

Verificar comando LP:

```bash
docker exec -it print-external which lp
```

Resultado esperado:

```text
/usr/bin/lp
```

---

# Diagramas UML e Arquitetura

## Diagrama de Componentes

```text
Sistema Cliente -> REST Controllers -> Services -> Print Providers -> CUPS/SO -> Impressora
                                         |
                                         v
                                   Repositories -> PostgreSQL
```

## Diagrama UML Simplificado

```text
ImpressaoController -> ImpressaoService -> PrintProvider
PrintProvider <|-- LinuxPrintProvider
PrintProvider <|-- WindowsPrintProvider
User <--> Role
```

## Sequência de Impressão

```text
Cliente -> Controller -> Service -> ProviderFactory
        -> Provider -> Sistema Operacional -> Impressora
```

# Roadmap

* [x] JWT Authentication
* [x] Role Based Authorization
* [x] PostgreSQL
* [x] Flyway
* [x] Rate Limiting
* [x] i18n
* [ ] Cadastro de Usuários
* [ ] Refresh Token
* [ ] Auditoria
* [ ] Logs Estruturados
* [ ] Observabilidade
* [ ] Integração LDAP
* [ ] Métricas Prometheus
* [ ] Docker Image Oficial

---

# Licença

Este projeto está licenciado sob a licença MIT.
