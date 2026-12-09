# kafka

Shared Kafka library for Scrumdapp services. It provides Spring Boot auto-configuration for:

- **Messaging**: `KafkaService` for sending messages, with the topic taken from the `@KafkaMessageTopic` annotation on the payload class.
- **Saga transactions**: `SagaTransactionHelper` / `SagaTransactionHandle` for services that take part in a saga.
- **Saga orchestration** (optional): `SagaOrchestratorHelper` / `SagaOrchestratorHandle` for services that coordinate a saga. Saga state is stored in the database through JPA.

## Installation

The package is published to our Reposilite Maven repository as `com.scrumdapp.pkgs:kafka`.

```groovy
repositories {
    mavenCentral()
    maven { url = uri('https://maven.pkgs.scrumdapp.com/releases') }
}

dependencies {
    implementation 'com.scrumdapp.pkgs:kafka:<version>'
}
```

The auto-configuration is picked up automatically. Configure the Kafka connection with the standard `spring.kafka.*` properties.

## Saga orchestrator

The orchestrator is disabled by default. To enable it:

1. Add `spring-boot-starter-data-jpa` to your service. This library declares it as `compileOnly`, so it is not pulled in for you.
2. Set the property:

   ```properties
   scrumdapp.saga.orchestrator.enabled=true
   ```

3. **Include the migrations yourself** (see below).

## Migrations

> [!IMPORTANT]
> This package does **not** run any database migrations. If you use this package with the saga orchestrator enabled, you have to include the migrations in your own service's migrations and apply them yourself.

The migrations live in [`migrations/`](migrations/) and are written in pgroll format:

| File | Description |
| --- | --- |
| `V001__init.yaml` | Creates the `saga_state` table |
| `V002__create_sequences.yaml` | Creates the `saga_state_seq` sequence used for IDs |

Copy these files into your service's migrations directory, keeping their order relative to your own migrations. When this package adds new migrations in a later version, copy those over as well when you upgrade.

Without these migrations, the orchestrator fails at runtime because the `saga_state` table and sequence do not exist.

## Development

```sh
./gradlew build
```

A Nix flake is provided for the development environment (`nix develop`, or `direnv allow` with the included `.envrc`).

Publishing happens through GitHub Actions on `v*` tags; see [`.github/workflows/publish.yml`](.github/workflows/publish.yml).
