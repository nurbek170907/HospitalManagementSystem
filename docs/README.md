# HospitalManagementSystem — Assignment 2

Java console application demonstrating data abstraction, encapsulation, inheritance, polymorphism and object relationships.

## Requirements
- JDK 17 or newer
- IntelliJ IDEA (Community Edition is sufficient)

## Run in IntelliJ IDEA
1. Open the `HospitalManagementSystem` folder.
2. Mark `src` as Sources Root if IntelliJ does not detect it automatically.
3. Open `src/Main.java` and run `Main.main()`.

## Run from Terminal
```bash
javac -d out src/*.java
java -cp out Main
```

## Class design
- `Person` is the superclass; it generates unique IDs and validates name and age.
- `Patient` and `Doctor` extend `Person` and override `displayInfo()` and `toString()`.
- `Patient` implements `Billable`; balance changes are encapsulated in `addCharge` and `payBill`.
- `Department` aggregates existing `Doctor` objects. Doctors can exist independently of a department.
- `Appointment` associates a `Patient` and a `Doctor`, and owns an `AppointmentDetails` object through composition.
- `Main` stores objects in arrays and demonstrates polymorphism through a `Person[]`.

## Console menu
1. Display patients
2. Display doctors
3. Display departments and doctors
4. Display appointments and details
5. Find a person by ID
6. Add a patient charge
7. Pay a patient bill
8. Update a doctor's specialization
0. Exit

## Validation and test evidence
See `../test-evidence/TESTS.md` for the required scenarios and a reproducible verification command. Invalid constructor values use safe defaults. Invalid setters and rejected financial operations preserve the existing state.

## GitHub submission
Create a public repository named `HospitalManagementSystem`, then from this project root:
```bash
git init
git add .
git commit -m "Complete Assignment 2 - Hospital Management System"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/HospitalManagementSystem.git
git push -u origin main
```
Do not submit only a ZIP: the LMS asks for the direct public GitHub repository link.
