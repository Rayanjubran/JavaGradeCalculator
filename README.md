# Java Student Grade Calculator

A Java console application that calculates student grade averages and determines whether a student has passed or failed.

This personal project demonstrates Java programming, input validation, code organisation, and automated testing with JUnit 5.

## Features

- Accept between 1 and 20 student marks.
- Validate that each mark is between 0 and 100.
- Calculate the average mark.
- Determine PASS or FAIL using a passing mark of 40.
- Reject invalid input and ask the user to try again.
- Display results clearly in the console.

## Technologies Used

- Java 17+
- JUnit 5
- Apache Maven
- IntelliJ IDEA

## Example Output

```text
STUDENT GRADE CALCULATOR
------------------------
How many marks (1-20)? 3
Enter mark 1 (0-100): 70
Enter mark 2 (0-100): 80
Enter mark 3 (0-100): 90
------------------------
Average Mark: 80.00
Result: PASS
```

## How to Run

1. Download or clone the repository.
2. Open the project in IntelliJ IDEA.
3. Load the Maven project using `pom.xml`.
4. Open `Main.java`.
5. Run the `main()` method.

## Automated Testing

JUnit 5 tests cover:

- Average calculations
- PASS and FAIL results
- Invalid marks
- Empty inputs
- Boundary values

Run the tests using:

```bash
mvn test
```

## Project Structure

- `Main.java` — User interaction and result display.
- `GradeCalculator.java` — Calculations and validation.
- `GradeCalculatorTest.java` — Automated unit tests.

## About This Project

This project was independently developed to demonstrate practical Java programming, software testing, and problem-solving skills.