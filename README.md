# Employee Analyzer

This is a simple Java program to analyze employee data.

It checks:
- Managers who are underpaid.
- Managers who are overpaid
- Employees with long reporting chains

## Rules
- Manager should earn at least 20% more than average salary of subordinates
- Manager should not earn more than 50% above average salary
- Reporting chain should not exceed 4 levels

## How to run

Build:
mvn clean package

Run:
java -jar target/employee-analyzer-1.0.jar


## Run tests
mvn test

## Assumptions
- Input CSV is valid
- No cyclic hierarchy
- CEO has no manager