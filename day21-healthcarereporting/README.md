# Day 21 – Healthcare Reporting and Containers

A minimal Java 17 service demonstrating a connection to MySQL 8.4 in Docker.

## Structure

```text
day21-healthcarereporting/
├── src/main/java/Main.java
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── .dockerignore
└── README.md
```

## Run

1. Open a terminal in this folder.
2. Make sure Docker Desktop is running.
3. Run:

```bash
docker compose up --build
```

Expected application output:

```text
Java application started.
MySQL connection successful.
Database health check: 1
```

The Java container exits after the connectivity check. MySQL remains running.

## Stop

```bash
docker compose down
```

To also delete the local database volume:

```bash
docker compose down -v
```

The credentials in `docker-compose.yml` are for local demonstration only. Use a secrets manager and restricted database account in production. This is a connectivity demonstration, not a complete healthcare reporting application.
