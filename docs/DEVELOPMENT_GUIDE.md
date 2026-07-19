# Development Guide

## Prerequisites

- Java 11 (both modules target Java 11 via Spring Boot 2.7.x)
- Maven 3.6+ (or use the bundled `./mvnw` wrapper — no local Maven install needed)
- MySQL 8.x running locally (or via Docker)
- A Gmail account with an [App Password](https://myaccount.google.com/apppasswords)
  if you want outgoing email (OTP/notifications) to actually work — otherwise
  leave `MAIL_USERNAME`/`MAIL_PASSWORD` blank and email calls will simply fail
  gracefully in the logs.

## 1. Create the databases

```sql
CREATE DATABASE insuranceservice;  -- used by insurance-portal
CREATE DATABASE healthservice;     -- used by insurance-service
```

Both services use `spring.jpa.hibernate.ddl-auto=update`, so tables are
created/updated automatically from the JPA entities on first run — no manual
schema or seed script is required to get started.

## 2. Configure environment variables

Each module has its own `.env.example`. Copy it and fill in real values:

```bash
cd insurance-portal
cp .env.example .env   # then edit .env

cd ../insurance-service
cp .env.example .env   # then edit .env
```

Spring Boot doesn't read `.env` files natively. Either:

- Export the variables in your shell before running (`export $(cat .env | xargs)` on Linux/macOS), or
- Pass them as `-D` system properties / `--key=value` args to `mvnw spring-boot:run`, or
- Use an IDE run configuration that loads `.env` (e.g. the EnvFile plugin in IntelliJ).

## 3. Run each service

```bash
# Terminal 1
cd insurance-portal
./mvnw spring-boot:run
# → http://localhost:8080

# Terminal 2
cd insurance-service
./mvnw spring-boot:run
# → http://localhost:7777
```

## 4. Run tests

```bash
cd insurance-portal && ./mvnw test
cd insurance-service && ./mvnw test
```

Each module's single test (`*ApplicationTests.contextLoads()`) boots the
full Spring context, which means it needs a **reachable MySQL database** —
point it at the same DB you configured in step 1/2, or run against a
throwaway local MySQL/Docker instance. This is also why CI runs a real
`mysql:8.0` service container (see `.github/workflows/ci.yml`) rather than
skipping tests.

> **If `./mvnw` fails with "Permission denied"**: the executable bit was
> lost (common after a zip/unzip or a Windows checkout). Fix with
> `chmod +x mvnw` in the module folder.

## Login roles

Both services use Spring Security with separate login flows per role.
Register through the relevant "register" page for the role you want to test
(e.g. hospital register, doctor sign-up, lab register, pharmacy register) —
there's no pre-seeded admin account; the default admin credentials come from
`APP_SECURITY_USERNAME` / `APP_SECURITY_PASSWORD` in your `.env`.

## Code style

- Follow `.editorconfig` (4-space indent for Java, 2-space for HTML/CSS/JS).
- Keep controller methods thin — push logic into the `service` layer.
- New config values go in `application.properties` as `${ENV_VAR:default}`
  and must be documented in the corresponding `.env.example`.
