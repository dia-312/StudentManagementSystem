🧩 Student Management System (Java Swing)

A desktop-based application for managing students' information, grades, search operations, and data import/export using CSV files — all built with Java and Swing GUI.

📌 Overview

This project implements a complete Student Management System with the following features:

✔ Add new students
✔ Delete students by ID
✔ Search and view student information
✔ Modify student grades
✔ Automatically calculate grade averages
✔ Import/Export student data as CSV
✔ Display all registered students

The system uses an interactive Swing-based GUI and stores student records in memory while allowing file operations for persistence.

📁 File Structure
StudentManagementSystem/
│
├── src/
│   └── javaapplication17/
│       ├── StudentManagementSystem.java   # Main GUI and application logic
│       └── Student.java                   # Student data model + average calculation
│
├── manifest.mf                            # Java manifest for executable JAR
├── build.xml                              # NetBeans build file (if NetBeans project)
├── nbproject/                             # NetBeans project configuration
├── dist/                                  # Created automatically when building JAR
│
└── README.md                              # Project documentation

🖥️ User Interface (GUI)

The project uses Java Swing menus with two main categories:

1. File Menu

Import: Load students from a .csv file

Export: Save current students to .csv

Exit: Close the application

2. Operations Menu

Add New Student

Delete Student

Search Student

Modify Grade

Change Grade

Display All Students

🔧 Running the Project
✔ Using NetBeans

Open the folder as a NetBeans project

Clean & Build

Run the project normally

✔ Running the JAR (if built)

If you have an executable JAR:

java -jar StudentManagementSystem.jar

📄 CSV Data Format

The import/export files follow this structure:

firstName,lastName,id,sex,g1,g2,g3,g4,g5,g6,g7,g8,g9,g10


Example:

Ali,Hayek,202401,male,88,77,95,91,85,90,89,76,80,92

🧮 Grade Calculations

Each student has 10 grades.

The program computes:

average = sum(grades) / 10


The average updates automatically whenever a grade is modified.

🚀 Features Summary
Feature	Description
Add Student	Insert new student record
Delete Student	Remove by student ID
Search	Lookup full student info
Modify Grade	Update a specific grade (1–10)
CSV Import	Load student list from file
CSV Export	Save all records to file
Display All	Print complete student database
🔄 Future Improvements

Add sorting by average or ID

Add table-based GUI instead of text dialogs

Add file validation and error reporting

Add search-by-name

Support saving as JSON

Add dark mode theme

👤 Author

Dia Arar
Student Management System — Java Swing
An-Najah National University

<p align="center"><b>⭐ If you like this project, consider starring the repository!</b></p>
