# Repository guide

## Java compatibility

Jackson 3 requires Java 17. Keep production code, test code, and dependencies compatible with Java 17. Build and test with JDK 17, as CI does using `.java-version`.

## Format and verify

Run these commands from the repository root with `JAVA_HOME` pointing to JDK 17. Use `./mvnw -version` to see which Java runtime Maven picked up.

1. Format all changes using the repository's Spotless configuration. Have Node.js and npm on `PATH` for its Prettier steps.

   ```sh
   ./mvnw enforcer:enforce spotless:apply
   ```
2. Run the full build and test suite.

   ```sh
   ./mvnw clean verify
   ```

To check formatting without editing files, run `./mvnw enforcer:enforce spotless:check`. In IntelliJ, use JDK 17 for both Maven run configurations.

## JSON and XML tests

Treat Jackson property names, ordering, null handling, and timestamp representations as part of the library's public contract. When changing a DTO, exercise both JSON and XML through the shared `BaseJsonTests` and `BaseXmlTests` fixtures in `src/test/java/com/mrlonis/test`. Their baseline and customized mappers use the same fixtures to catch accidental dependence on mapper settings.
