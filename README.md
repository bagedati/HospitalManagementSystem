# HospitalManagementSystem

Java console application for **Assignment 2: Data Abstraction and Object Relationships** (Object-Oriented Programming, Astana IT University).

## Project Overview

This project models a hospital management domain using core Object-Oriented Programming (OOP) principles:
- **Encapsulation & Data Validation**: Private fields, no public setter for `id` or `Patient.outstandingBalance`, private validation helpers, safe constructor defaults (`"Unknown"`, `"Not assigned"`, `0`), and state-preserving setters/operations returning `boolean`.
- **Inheritance & Access Modifiers**:
  - `Person` is the **direct superclass** of `Patient` and `Doctor`.
  - `java.lang.Object` is their **indirect superclass** (demonstrated by overriding `toString()`).
  - `protected int id` is accessed directly inside `Patient` and `Doctor`, while `private` fields (`name`, `age`) are accessed through public getters.
  - Package-private helper `Person.getDirectoryLabel()` is called by `Department` and `Appointment` within the same package.
- **Abstraction & Polymorphism**:
  - `Billable` interface defines `addCharge(double amount)` and `payBill(double amount)`, implemented by `Patient`.
  - `Person[]` stores both `Patient` and `Doctor` instances and calls `displayInfo()` polymorphically.
- **Object Relationships**:
  - **Aggregation**: `Department` holds a `Doctor[]` array of externally created `Doctor` objects that exist independently.
  - **Association**: `Appointment` references existing `Patient` and `Doctor` objects created outside `Appointment`.
  - **Composition**: `Appointment` creates and owns a `private final AppointmentDetails` instance internally.

## Project Structure

```text
HospitalManagementSystem/
├── src/
│   ├── Billable.java
│   ├── Person.java
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Department.java
│   ├── AppointmentDetails.java
│   ├── Appointment.java
│   └── Main.java
├── docs/
│   └── uml-class-diagram.png
├── .gitignore
└── README.md
```

## UML Class Diagram

![UML Class Diagram](docs/uml-class-diagram.png)

## How to Run

### In IntelliJ IDEA
1. Open the `HospitalManagementSystem` project folder in IntelliJ IDEA.
2. Ensure JDK 11 or higher is configured in **Project Structure**.
3. Open `src/Main.java` and click the **Run** button (`Main.main()`).

### From Terminal
```bash
javac src/*.java -d out
java -cp out Main
```

## Console Menu Options
- `1` — Display all patients
- `2` — Display all doctors
- `3` — Display departments and their doctors
- `4` — Display appointments and their details
- `5` — Find a person by ID
- `6` — Add a patient charge
- `7` — Pay a patient bill
- `8` — Update a doctor's specialization
- `0` — Exit

## Test Scenarios & Results

| # | Test Scenario | Input | Expected Result | Actual Result |
|---|---|---|---|---|
| 1 | Create patient and doctor objects | Create 3 `Patient` and 3 `Doctor` instances (both constructors) | Unique IDs across both subclasses (1 to 6) | IDs assigned sequentially: Patients 1, 2, 3; Doctors 4, 5, 6 |
| 2 | Invalid name, age or salary | Constructor/setter with `""`, `-5`, `150`, or `-1000` | Safe constructor default (`"Unknown"`, `0`) or unchanged existing value | Constructor applies safe defaults; setters return `false` and preserve state |
| 3 | Charge 2000 to balance 5000 | Menu `6` -> Patient ID `1` -> Amount `2000` | Balance becomes `7000.00` | `Success: Charge added. New balance: 7000.00` |
| 4 | Pay 3000 from balance 7000 | Menu `7` -> Patient ID `1` -> Amount `3000` | Balance becomes `4000.00` | `Success: Payment accepted. Remaining balance: 4000.00` |
| 5 | Pay 5000 from balance 4000 | Menu `7` -> Patient ID `1` -> Amount `5000` | Rejected; balance unchanged (`4000.00`) | `Error: Payment rejected. Amount must be positive and cannot exceed balance (4000.00).` |
| 6 | Zero, negative or nonfinite amount | Menu `6`/`7` -> Patient ID `1` -> Amount `0`, `-500`, `NaN`, or `Infinity` | Rejected; balance unchanged (`4000.00`) | `Error: Charge/Payment rejected...` Balance remains `4000.00` |
| 7 | Update a doctor specialization | Menu `8` -> Doctor ID `4` -> `"Interventional Cardiology"`, then Menu `4` | Appointment displays updated value | Appointment 1 displays `Specialization: Interventional Cardiology` |
| 8 | Display department / appointment | Menu `3` and Menu `4` | Correct linked objects and owned details | Departments list linked doctors; Appointments show linked patient, doctor, and owned date/time/room |
| 9 | Unknown ID or invalid menu input | Menu `abc`, Menu `99`, or Menu `5` -> ID `999` | Error message; menu continues | Clear error message displayed without crashing; menu loop continues |
| 10 | Select Exit | Menu `0` | Application terminates normally | `Exiting Hospital Management System. Goodbye!` and process exits with code 0 |
