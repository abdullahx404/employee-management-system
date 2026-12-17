# Employee Management System

A Java 17 Maven application for annual salary and monthly bonus calculations.

## Rules

- Annual salary is monthly salary multiplied by 12.
- Monthly salary below Rs. 100,000 earns a 10% bonus.
- Monthly salary of Rs. 100,000 or more earns a 15% bonus.
- Negative monthly salaries and blank employee names are rejected.

## Build and test

Run the requested Maven lifecycle steps from the project root:

```shell
mvn clean
mvn compile
mvn test
mvn package
```

GitHub Actions also runs `mvn clean verify` for pushes to `main` and pull requests targeting `main`.
