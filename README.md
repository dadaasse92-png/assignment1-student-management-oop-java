# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This project is a Student Management System written in Java using Object-Oriented Programming (OOP) principles. It models students and courses, manages student records and course enrollment, and calculates statistics using arrays and methods.

The project combines core Java concepts learned in class:
- Variables, data types, conditional statements (`if`/`else`), and loops (`for`)
- Classes, objects, constructors, `private` fields, getters/setters, and `toString()`
- Composition (`Course` containing an array of `Student` objects) and static array-processing methods in `Main`

## B. Class Descriptions
### `Student`
- **Private fields**: `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor**: Accepts `name`, `id`, and `major`, and sets `gpa = 0.0` and `credits = 0`.
- **Methods**: Getters and setters for all fields, `addCredits(int c)` to add credits, `updateGPA(double newGPA)` to update GPA with validation, `isHonors()` returning `true` if `gpa >= 3.5`, and `toString()` for readable output.

### `Course`
- **Private fields**: `courseName`, `instructor`, and `Student[] students`.
- **Composition**: A `Course` object holds an array of `Student` objects created in the constructor.
- **Methods**: `addStudent(Student s, int index)` with bounds and `null` checks, `courseAverageGPA()` to compute the average GPA of added students, `highestCreditStudent()` to find the student with the most credits, and `toString()` for a course summary.

## C. Instructions to Compile and Run
Open a terminal inside the `src` folder and run:

```bash
javac *.java
java Main
```

## D. Screenshots
Program execution output (`docs/screenshots/output.png`):

![Program Output](output.png)

## E. Reflection
Working on this assignment reinforced how encapsulating fields with `private` access modifiers and validating values inside setters or methods prevents invalid states such as negative credits or out-of-range GPAs. Designing `Course` with an array of `Student` objects also showed how composition keeps data organized while requiring careful checks for `null` elements and array boundaries during traversal and calculations.