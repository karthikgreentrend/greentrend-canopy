# Greentrend API Automation Framework (greentrend-canopy)

## Overview
`greentrend-canopy` is a production-grade API automation framework designed for the Greentrend sustainability platform to validate backend services like carbon footprint and emission calculations.

It heavily utilizes tools like REST Assured, Cucumber (BDD), JUnit 5, Lombok, AssertJ, and Owner, and employs parallel execution through JUnit Platform to drastically cut down execution time.

## Architecture & Best Practices
- **BDD Ready**: Built with Cucumber, keeping test definitions readable for business stakeholders.
- **Thread Safety**:
  - Uses **PicoContainer** to maintain a per-scenario execution context (`TestContext`), completely isolating shared state.
  - Features a built-in `TokenManager` which uses `synchronized` blocks and a 60-second expiry buffer to reliably orchestrate OAuth2 Client Credential operations across concurrent threads.
- **Environment Agnostic**: Leverages the `Owner` library to load configurations sequentially via environment variables, properties, and default files.
- **Lombok Enabled**: Reduced boilerplate across Service layers and POJOs.

## Requirements
- Java 17+
- Maven 3+

## Setup & Running the Tests

1. Compile the framework dependencies cleanly:
   ```bash
   mvn clean compile
   ```

2. Execute the BDD tests in parallel:
   ```bash
   mvn test
   ```

## Folder Structure
- `src/main/java/com/greentrend/api/models` - Encapsulates POJO builders.
- `src/main/java/com/greentrend/api/services` - REST API clients defining base configurations and endpoints.
- `src/main/java/com/greentrend/api/context` - State management specific to threads/scenarios.
- `src/main/java/com/greentrend/api/utils` - Thread-safe authenticators and config helpers.
- `src/test/resources/features` - Gherkin scenarios.

## Security Overview
This framework handles API tokens. Local secrets can be managed via `src/main/resources/config.properties`. Do not commit actual application secrets to version control. Pass environment variables via CI pipelines internally.
