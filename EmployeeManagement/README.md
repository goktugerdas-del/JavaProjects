# EmployeeManagement

Console employee tracking system built with object-oriented programming. It manages full-time and part-time employees, their salaries and performance scores. The program prompts are in Turkish.

## Features

- Add full-time (base salary + bonus) and part-time (hours x hourly rate) employees
- List all employees and search by employee number
- Show the highest-paid employee and the successful employees
- Show the total employee count

## Structure

| File | Role |
|------|------|
| `Employee.java` | Base class with shared data, performance scores and a static employee counter |
| `FullTimeEmployee.java` | Subclass with its own salary calculation |
| `PartTimeEmployee.java` | Subclass with its own salary calculation |
| `EmployeeManagement.java` | `main` method and the menu |

## Concepts

Inheritance, method overriding, `ArrayList`, static members, `Scanner`.

## Run

```bash
javac *.java
java EmployeeManagement
```
