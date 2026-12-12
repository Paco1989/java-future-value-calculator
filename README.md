# W5HandsOn10 — Future Value Calculator

## Project Overview

A Java console application that calculates the future value of monthly investments, stores completed calculations in a LinkedList, and displays a sorted summary when the application terminates.

## Learning Objective

CO14 — Implement Java data structures to manage, organize, retrieve, and sort application data.

## Development Environment

- IDE: Eclipse
- Java: JavaSE-25
- Module: FutureValue
- Package: futurevalue
- Dependencies: Standard Java libraries only

## Functional Requirements

- Collect monthly investment, annual interest rate, and investment duration.
- Calculate future value using monthly compounding.
- Store each calculation as a FutureValue object.
- Retain calculation objects in a LinkedList.
- Implement the Comparable interface.
- Sort calculations by future value in ascending order.
- Display all calculations before terminating.

## Project Structure

```text
FutureValue/
├── .classpath
├── .project
├── .settings/
├── src/
│   ├── module-info.java
│   └── futurevalue/
│       ├── FutureValue.java
│       ├── FutureValueApp.java
│       └── package-info.java
├── README.md
└── ACCEPTANCE_TESTING.md
```

## Class Responsibilities

### FutureValue.java

Encapsulates investment parameters and calculated results. Implements Comparable to establish natural ordering based on future value.

### FutureValueApp.java

Manages console input, object creation, LinkedList storage, sorting, and formatted output.

## Object-Oriented Programming Concepts

- Encapsulation through private instance variables and public getter methods.
- Abstraction through a private calculation method.
- Generics through LinkedList<FutureValue>.
- Interface implementation through Comparable<FutureValue>.
- Composition through a collection of FutureValue objects.

## Command-Line Compilation and Execution

This application can be compiled and executed independently of Eclipse using the Java Development Kit (JDK).

### Clone Repository

```bash
git clone https://github.com/Paco1989/java-future-value-calculator.git
cd java-future-value-calculator
```

### Compile

```bash
javac -d bin src/module-info.java src/futurevalue/*.java
```

### Execute

```bash
java --module-path bin -m FutureValue/futurevalue.FutureValueApp
```

## Independent Deployment Verification

The repository was cloned into a separate testing directory to verify portability and reproducibility.

| Verification | Result |
|---|---|
| Repository clone | SAT |
| Source code integrity | SAT |
| Compiled files excluded | SAT |
| Independent compilation | SAT |
| Command-line execution | SAT |
| Calculation accuracy | SAT |
| Ascending future value sorting | SAT |
| Normal application termination | SAT |

## Quality Assurance Summary

- Development acceptance tests: 37/37 SAT
- Independent deployment tests: 8/8 SAT
- Total manual acceptance checks: 45/45 SAT
- External dependencies: None

Testing was conducted through incremental development and independent repository verification.

## Technical Skills Demonstrated

- Java programming
- Object-oriented programming
- Encapsulation and abstraction
- Java Collections Framework
- LinkedList and generics
- Comparable interface
- Object sorting
- Java Platform Module System
- Javadoc documentation
- Manual software acceptance testing
- Git and GitHub version control
- Independent software deployment verification

## Execution Instructions

1. Import the project into Eclipse.
2. Verify JavaSE-25 is available.
3. Build the project.
4. Open FutureValueApp.java.
5. Select Run As > Java Application.
6. Enter the investment parameters.
7. Enter y to continue or n to display the sorted summary and terminate.

## Sample Output

```text
ALL CALCULATIONS

Inv/Mo.      Rate     Years       Future Value
$100.00      8.0%     10            $18,416.57
$125.00      8.0%     10            $23,020.71
$150.00      8.0%     10            $27,624.85

Bye!
```

## Acceptance Testing

All 37 development acceptance tests passed during local operational testing.

Refer to ACCEPTANCE_TESTING.md for the test results.

## Known Limitations

- Calculation history is maintained in memory and is not saved after termination.
- Non-numeric inputs are not handled.
- Calculations assume a constant interest rate and contributions at the beginning of each month.
- No external libraries are required.