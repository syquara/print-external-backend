# Print External API

API REST em Java e Spring Boot para autenticar usuários e encaminhar documentos codificados em Base64 para impressão. A aplicação oferece seleção de provedor por configuração, controle de acesso com JWT e persistência de usuários e perfis no PostgreSQL.

## Funcionalidades

- Autenticação e emissão de token JWT.
- Envio de documentos para impressão pela API.
- Provedores selecionáveis por sistema: `windows` ou `cups`.
- Controle de acesso por roles (`ROLE_ADMIN` e `ROLE_USER`).
- Limitação de requisições para login e impressão.
- Migrações automáticas de banco de dados com Flyway.
- Documentação interativa com Swagger/OpenAPI.
- Mensagens em português e inglês.

## Requisitos

- JDK 25, conforme configurado no `pom.xml`.
- PostgreSQL 17 (ou compatível).
- Maven 3.9+ ou o Maven Wrapper incluído (`mvnw` / `mvnw.cmd`).
- Para impressão Linux: CUPS e comando `lp`, além de uma impressora configurada no servidor.

> O `Dockerfile` atual usa uma imagem Java 21, enquanto o projeto configura Java 25. Alinhe a versão da imagem com o JDK do projeto antes de construir a imagem Docker.

## Configuração

A aplicação usa a porta `8090`. Os profiles disponíveis são `local` e `prod`; ambos têm propriedades em `src/main/resources/application-<profile>.properties`. Configure a conexão PostgreSQL, o provedor de impressão e os parâmetros de segurança por variáveis de ambiente ou configuração externa adequada ao ambiente.

Propriedade do provedor:

```properties
print.provider=windows
```

Ou, para usar CUPS:

```properties
print.provider=cups
```

O profile `local` seleciona `windows`; `prod` seleciona `cups`. Para CUPS, a implementação atual envia os trabalhos para a fila `Brother_DCP_T530DW`, que precisa existir no servidor.

## Banco de dados

Crie um banco PostgreSQL chamado `print_external` e configure usuário e senha conforme seu ambiente. O projeto executa as migrations Flyway automaticamente durante a inicialização. Os arquivos ficam em:

```text
src/main/resources/db/migration
```

As migrations atuais criam as tabelas de segurança, os perfis padrão e um usuário administrador inicial. Defina uma senha segura para o usuário inicial antes de disponibilizar a aplicação.

O Docker Compose em `docker/docker-compose.yml` inicia somente o PostgreSQL. A API deve ser iniciada separadamente.

## Executar localmente

Na raiz do projeto, inicie o banco PostgreSQL e execute:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

Em Linux/macOS:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

Para compilar e executar o JAR:

```bash
./mvnw clean package
java -jar target/print-external-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
```

## Endpoints principais

| Método | Caminho | Acesso | Descrição |
| --- | --- | --- | --- |
| `GET` | `/isAlive` | Público | Verifica disponibilidade da API |
| `POST` | `/auth/login` | Público | Autentica e retorna JWT |
| `POST` | `/v1/print` | Administrador | Envia documento para impressão |
| `POST` | `/v1/user` | Autenticado | Cria usuário; requer privilégios administrativos |

Após iniciar, a documentação da API fica disponível em:

- Swagger UI: `http://localhost:8090/swagger-ui/index.html`
- OpenAPI: `http://localhost:8090/v3/api-docs`

## Autenticação e impressão

Autentique-se enviando `username` e `password` para `POST /auth/login`. Use o token retornado no cabeçalho das chamadas protegidas:

```http
Authorization: Bearer <token>
```

Exemplo do corpo para `POST /v1/print`:

```json
{
  "fileName": "documento.pdf",
  "base64File": "JVBERi0xLjQK...",
  "copies": 1,
  "pageSize": "A4"
}
```

`fileName` e `base64File` são obrigatórios. O conteúdo pode ser Base64 puro ou um Data URI com prefixo `data:...;base64,`. Os demais parâmetros de impressão são opcionais; os valores aceitos estão descritos na documentação Swagger.

## Docker

O arquivo `docker/docker-compose.yml` sobe apenas o PostgreSQL:

```bash
docker compose -f docker/docker-compose.yml up -d
```

O `Dockerfile` constrói a imagem da API a partir do JAR em `target/`. Gere o JAR primeiro e confira a compatibilidade da versão Java indicada no Dockerfile. Para impressão via CUPS em Linux, o container também precisa ter acesso ao serviço CUPS e à fila de impressão do host.

## Testes

```bash
./mvnw test
```

No Windows, use `mvnw.cmd test`.

## Estrutura

```text
src/main/java/com/print/external/
├── config/       # Configuração Spring, segurança e OpenAPI
├── controller/   # Endpoints REST
├── dto/          # Modelos de requisição e resposta
├── entity/       # Entidades JPA
├── repository/   # Acesso ao PostgreSQL
├── security/     # JWT e limites de requisição
└── service/      # Autenticação, usuários e impressão

src/main/resources/
├── db/migration/ # Migrações Flyway
└── i18n/         # Mensagens localizadas
```

## Documentação complementar

- [Documentação em português](md/DOC_BR.md)
- [Documentation in English](md/DOC_EN.md)
- [Notas de configuração e deploy](md/configs.md)
