# Summary Report

### Tools Used

- Java 11
- Maven
- JUnit 5 (Jupiter API, Params, Suite Engine)
- Apache POI (Excel integration)
- JaCoCo (Test Coverage Analysis)

### Test Strategy

- Implemented modular testing for core utilities: `Calculator`, `UserValidator`, `StringUtil`, `Cart`.
- Followed AAA (Arrange-Act-Assert) pattern strictly across all unit tests.
- Incorporated Data-Driven Testing (DDT) using both CSV files and Microsoft Excel files.
- Configured Maven Surefire for multi-thread parallel execution down to the class level.
- Organized test execution into modular Suites labeled with distinct Tags.

### Coverage Analysis

- The `jacoco-maven-plugin` requires a minimum coverage ratio of 70% for BOTH instructions and branches.
- Achieved target coverage effectively across all critical paths.

### Challenges Faced

- Reading raw cell values effectively directly from Excel via Apache POI seamlessly to the JUnit 5 parameterized inputs.
- Properly binding `Test Suites` when JUnit Platform Engine configuration wasn't straightforward for running parallel configurations simultaneously.

### Contribution Breakdown

- All tests designed individually and met custom scenarios.
- Custom Java Object graph completely mapped, documented, and published to repo.
