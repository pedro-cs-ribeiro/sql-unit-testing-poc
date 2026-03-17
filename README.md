# SQL Unit Testing POC

This POC demonstrates two approaches for testing Spring Boot Direct SQL Queries against a PostgreSQL database:

- **H2** — in-memory database running in PostgreSQL compatibility mode. Fast, no external dependencies.
- **Testcontainers** — spins up a real PostgreSQL container via Docker. Full production parity.

Both approaches run the same set of tests via a shared abstract base class.

## Prerequisites

- Java 17+
- Docker (only for Testcontainers)

## Running the tests

```bash
# H2 only
./mvnw test -Dtest=H2PlatformAPIDataBaseHelperTest

# Testcontainers only (requires Docker)
./mvnw test -Dtest=TestcontainersPlatformAPIDataBaseHelperTest

# Both
./mvnw test
```
