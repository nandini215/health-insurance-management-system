# Deployment Guide

This is a general-purpose guide for deploying both Spring Boot services to a
VM or container host. Adjust to your actual infrastructure.

## 1. Build production JARs

```bash
cd insurance-portal && ./mvnw clean package -DskipTests
cd ../insurance-service && ./mvnw clean package -DskipTests
```

This produces `target/*.jar` in each module.

## 2. Provision MySQL

Use a managed MySQL instance (RDS, Cloud SQL, etc.) or a MySQL container.
Create the `insuranceservice` and `healthservice` databases as described in
the [Development Guide](DEVELOPMENT_GUIDE.md).

## 3. Configure environment variables

Set the variables from each module's `.env.example` as real environment
variables on the host/container — **never bake real secrets into the JAR or
a Docker image layer.** At minimum:

```
DB_HOST, DB_PORT, DB_NAME, DB_USERNAME, DB_PASSWORD
MAIL_USERNAME, MAIL_PASSWORD
APP_SECURITY_USERNAME, APP_SECURITY_PASSWORD
SERVER_PORT
PDF_OUTPUT_DIR   # insurance-service only — mount a persistent volume here
```

## 4. Run

```bash
java -jar insurance-portal/target/insurance-*.jar
java -jar insurance-service/target/InsuranceService-*.jar
```

Put each behind a reverse proxy (Nginx/Caddy) that terminates HTTPS and
forwards to `localhost:8080` and `localhost:7777` respectively.

## 5. Containerizing (optional)

A minimal `Dockerfile` per module looks like:

```dockerfile
FROM eclipse-temurin:11-jre
WORKDIR /app
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:

```bash
docker build -t insurance-portal ./insurance-portal
docker run -p 8080:8080 --env-file insurance-portal/.env insurance-portal
```

## 6. Persistent storage

`insurance-service` writes generated PDF reports to `PDF_OUTPUT_DIR`. In a
container deployment, mount this as a volume so reports survive container
restarts.

## Notes

- These services currently store uploaded files (`FileUploadController`,
  `PdfUpload`) on local disk — for a multi-instance deployment, move this to
  shared/object storage (e.g. S3) instead of the local filesystem.
- No HTTPS/TLS is configured inside the apps themselves — terminate TLS at
  the reverse proxy.
