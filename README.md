# Assignment 1: Classes and Objects (OOP, Java)

**Astana IT University** — Object-Oriented Programming  
**Student Barcode:** `260710`  
**Instructor:** Alexey Fedenko

## Overview

A console Java program that assigns university gym lockers to students using only plain arrays (no collections or external libraries):

- **`Student`** (`src/Student.java`): stores student name and bag size (`1–100 l`) with validation.
- **`Locker`** (`src/Locker.java`): stores locker number, size (`1–100 l`), and current `Student` owner (`null` when free).
- **`LockerRoom`** (`src/LockerRoom.java`): manages `Locker[]` with best-fit assignment (Rule 2), one-locker-per-student enforcement (Rule 3), `take`, `where`, `status`, and `report`.
- **`Main`** (`src/Main.java`): handles console input/output only; all validation and rules stay inside the classes.
- **`Tests`** (`src/Tests.java`): 15 automated checks covering normal, edge, and invalid-input cases.

## Compile & Run

```bash
javac -d out src/*.java
java -cp out Main
```

Run the automated test suite:

```bash
java -cp out Tests
```

## Example Commands

```text
6
10 20 20 30 50 80
put Aliya 15
put Dias 25
where Dias
take Aliya
status
report
exit
```

## Report

The formatted submission report (including UML class diagram, screenshots for Tasks 1–3 & 5, Task 4 output for barcode `260710`, Task 3 theory answer, and AI usage note) is saved in [`Assignment1_Report_260710.pdf`](Assignment1_Report_260710.pdf).
