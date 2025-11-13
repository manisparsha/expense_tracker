# Running Tests

## Backend Tests (Java/Spring Boot)

### Running Unit Tests

To run all unit tests for the backend:

```bash
mvn test
```

### Running Specific Test Classes

To run a specific test class:

```bash
mvn -Dtest=UserServiceTest test
```

### Running Tests with Coverage

To generate a coverage report:

```bash
mvn jacoco:prepare-agent test jacoco:report
```

The coverage report will be available at `target/site/jacoco/index.html`.

## Frontend Tests (React.js)

### Running Unit Tests

To run all frontend tests:

```bash
cd frontend
npm test
```

### Running Tests in Watch Mode

To run tests in watch mode (re-runs tests on file changes):

```bash
cd frontend
npm test -- --watch
```

### Running Tests with Coverage

To run tests with coverage report:

```bash
cd frontend
npm test -- --coverage
```

## Continuous Integration

The project is configured to run tests automatically in a CI environment. Tests are executed as part of the build process to ensure code quality and prevent regressions.

## Test Structure

### Backend Tests
- Located in `src/test/java/com/expense/tracker/`
- Unit tests for services using JUnit and Mockito
- Integration tests for controllers and repositories

### Frontend Tests
- Located in `frontend/src/__tests__/` (if created)
- Unit tests for components and utilities
- Integration tests for user interactions

## Best Practices

1. **Test Coverage**: Aim for >80% code coverage
2. **Test Isolation**: Each test should be independent
3. **Mocking**: Use mocks for external dependencies
4. **Naming**: Use descriptive test method names
5. **Assertions**: Make assertions specific and meaningful