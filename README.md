# Sistema CFTV

Jakarta EE (JSF) web application for managing CFTV operations — clients, DVRs/cameras, service orders, attendant records, recording verifications and users — with Hibernate ORM persistence and a Liquibase-managed schema.

## Features

- Client management (`Cliente`) with city/bairro hierarchy (`Cidade`, `Bairro`) and order contacts (`Contato`).
- DVR/camera management (`Dvr`): serial number, model/fabricante, IP/mask/gateway/DNS, and online/offline state via `Porta`/`StatusPortas`.
- Service order management (`OrdemServico`): priority (Normal/Urgente/Prioridade), motivo, solicitante, linked client, DVR and contacts; atendimentos (`Atendimento`) and closures (`FechamentoOs`) with motivo, data, técnico and observações.
- Recording verification records (`VerificacaoGravacao`): status, HD, number of recordings and test date, linked to a DVR and user.
- User management with privileges: `USUARIO`, `SUPERVISOR`, `ADMINISTRADOR`.
- JSF validators: DVR serial must not be reused (`SerialValidador`); closure date cannot be after today (`DataFechamentoOsValidador`).
- Login/logout via form login (`Login.xhtml`); passwords are stored and compared as SHA-512 hashes.

## Tech Stack

- Java 17, Maven
- Jakarta EE 11 web API, JSF (Mojarra 4.1), CDI (Weld)
- Hibernate ORM 7 (entities + repository interfaces with JPA Criteria-based DAO implementations)
- Bean Validation (Hibernate Validator), Yasson
- Liquibase 5 (changelog)
- MySQL Connector/J 8.0.22, PostgreSQL JDBC driver 42.7.15
- Front-end assets: Bootstrap, jQuery, Feather (`src/main/webapp/resources/vendors`)

## Prerequisites

- JDK 17 (the build targets Java 17)
- Maven 3.x
- Docker and Docker Compose (to run the provided compose files)

## Installation

### Docker (recommended)

```bash
docker compose -f docker-compose-dev-postgresql.yml up -d --build
```

This starts a PostgreSQL container (bitnami/postgresql) and builds the app from the `Dockerfile` (multi-stage: `maven:3.10-amazoncorretto-17-debian` → `tomcat:11.0.4-jre17-temurin-noble`). The build receives the database connection via `DATABASE_URL`, `DATABASE_USER`, `DATABASE_PASSWORD` and `DATABASE_DRIVER` build args; the MySQL connector and PostgreSQL driver jars are copied into Tomcat and the WAR (`target/sistema.war`) is deployed to the Tomcat `webapps` directory. The MySQL-based variants are available in `docker-compose.yml` and `docker-compose-dev.yml`.

### Local (without Docker)

```bash
mvn clean package
```

This produces `target/sistema.war`. Deploy the WAR to a Tomcat instance; the application expects a JNDI DataSource resource named `sistema` (see `src/main/webapp/META-INF/context.xml`).

## Configuration

Environment variables used by `HibernateUtil` (and expected as `Dockerfile` build args):

- `DATABASE_URL` — default: `jdbc:postgresql://localhost:5432/sistema_cftv`
- `DATABASE_USER` — default: `docker`
- `DATABASE_PASSWORD` — default: `docker`
- `DATABASE_DRIVER` — default: `org.postgresql.Driver`

The DataSource is exposed as a JNDI resource named `sistema` (referenced by `web.xml` and by `LiquibaseProducer` via `@Resource(name = "sistema")`). The checked-in `src/main/webapp/META-INF/context.xml` configures `jdbc:postgresql://localhost:5432/sistema_cftv` with user `docker` and password `docker`.

Database schema and seed data are managed by Liquibase via `src/main/resources/db/db.changelog-master.yaml`, which includes `db/changelog/001_create_tables.sql` and `db/changelog/002_insert_default_values.sql`. The seed inserts a default admin account (`nomeUsuario: admin`, privilege `ADMINISTRADOR`) and the Rio de Janeiro bairros.

Security roles are defined in `src/main/webapp/WEB-INF/web.xml`: `USUARIO`, `SUPERVISOR` and `ADMINISTRADOR`.

## Usage

With the Docker setup, the app is served under the servlet context path of the `sistema` WAR:

1. Open `http://localhost:8080/sistema/Login.xhtml` and log in (default seeded account: `admin`, privilege `ADMINISTRADOR`).
2. `Home.xhtml` is the welcome file and lists open service orders (those without a closure).
3. Use the cadastro/consulta pages: `CadastroCliente`, `CadastroSistemaDeCameras`, `CadastroOrdemServico`, `CadastroUsuario`, `CadastroTeste`, `ConsultaCliente`, `ConsultaOs`, `ConsultaUsuario`, `ConsultaTeste`, `MotivoOs`, `FechamentoOs`.
4. Access rules in `web.xml`: `ADMINISTRADOR` has full access; `SUPERVISOR` and `USUARIO` have restricted access to specific pages; violations render `403.xhtml`.

## Project Structure

```
pom.xml
Dockerfile
docker-compose.yml
docker-compose-dev.yml
docker-compose-dev-postgresql.yml
src/main/java/com/felipe
├── converter/    # JSF converters (dates, enums, enum-to-model)
├── model/        # JPA entities
├── repository/   # repository interfaces and JPA Criteria DAO implementations
├── util/         # Hibernate session/EntityManager handling, Liquibase producer
├── validadores/  # Faces validators
└── view/         # JSF beans (cadastros/, consulta/, SegurancaBean, etc.)
src/main/resources/db/changelog/  # Liquibase changes
src/main/webapp/   # XHTML pages, templates, resources
```
