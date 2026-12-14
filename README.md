# Student Record System

A simple console-based Java program to manage student records (add, view, search, update, delete). Data is saved in a CSV file so it stays after closing the program.

**University:** HITMS University, Hyderabad, Pakistan
**Department:** Software Engineering
**Batch:** 2025 | **Semester:** 3 (2nd year) | **Section:** Alpha

## Group Members

| Name   | Roll No |
|--------|---------|
| Anas   | 075     |
| Taha   | 089     |
| Harman | 041     |
| Muneeb | 111     |
| Minhaj | 031     |

## Features

- Add a new student (duplicate roll numbers are not allowed)
- View all students (sorted by roll no)
- Search by roll no or by name
- Update a student's details
- Delete a student
- Records are saved automatically in `data/students.csv`

## Project Structure

```
student-record-system/
├── src/
│   ├── Main.java            # menu and user input
│   ├── Student.java         # student data
│   └── StudentManager.java  # add, search, update, delete, file saving
├── data/students.csv        # saved records
├── docs/                    # report and presentation
└── README.md
```

## How to Run

You need JDK 8 or newer. Open a terminal in the project folder:

```
mkdir out
javac -d out src/*.java
java -cp out Main
```

(Run from the project's main folder so the program can find `data/students.csv`.)

## Concepts Used

Classes and objects, encapsulation (private fields with getters/setters), ArrayList, file handling (FileReader/FileWriter), exception handling, input validation.
