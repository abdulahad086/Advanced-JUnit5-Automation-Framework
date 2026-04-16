# Setup Note

- **JDK:** Java 11
- **Build Tool:** Maven (3.11 for compiler, 3.2.3 for Surefire)
- **Dependencies:**
  - JUnit 5 API, Engine, Params
  - Apache POI for Excel data-driven testing
  - JaCoCo for code coverage report
- **How to Build and Run test suite:**
  `mvn clean test` - runs the full suite in concurrent (parallel) mode and generates the coverage report inside `/target/site/jacoco/index.html`
