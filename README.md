# Student Management System

A simple **console-based Student Management System** built in **Java**, developed as a B.Tech CSE 4th Semester Software Development assignment. The project demonstrates core **Object-Oriented Programming (OOP)** concepts, exception handling, and modular project design.

---

## 1. Project Overview

The Student Management System allows an administrator (user) to manage student records through a menu-driven console application. It supports adding, viewing, searching, updating, and deleting student records, with input validation to ensure data integrity. All records are stored in memory using an `ArrayList` for the duration of the program's execution.

---

## 2. Features

- Add a new student record with full field validation
- Display all student records in a tabular format
- Search for a student using their Roll Number
- Update an existing student's details
- Delete a student record
- Menu keeps repeating until the user selects **Exit**
- Robust input validation and exception handling:
  - Roll Number must be unique
  - Name cannot be empty
  - Age must be between 16 and 35
  - Mobile Number must be exactly 10 digits
  - Non-numeric input for numeric fields is safely handled without crashing

---

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java (JDK 17+) | Core programming language |
| `java.util.ArrayList` | In-memory data storage |
| `java.util.Scanner` | Reading console input |
| OOP Concepts | Encapsulation, modular class design |
| Custom Exceptions | Data validation via `InvalidStudentDataException` |
| Git & GitHub | Version control and source hosting |

---

## 4. Folder Structure

```
StudentManagementSystem/
│
├── Main.java                      # Entry point; menu-driven console UI
├── Student.java                   # Student entity (POJO) class
├── StudentService.java            # Business logic, validation, ArrayList storage
├── InvalidStudentDataException.java  # Custom checked exception for validation errors
└── README.md                      # Project documentation
```

---

## 5. Class and Method Explanation

### 5.1 `Student.java`
Represents a single student record as a plain data object (POJO).

- **Fields (private):** `rollNumber`, `name`, `branch`, `semester`, `age`, `mobileNumber`
- **Constructor:** `Student(rollNumber, name, branch, semester, age, mobileNumber)` — creates a fully populated student object.
- **Getters:** `getRollNumber()`, `getName()`, `getBranch()`, `getSemester()`, `getAge()`, `getMobileNumber()` — provide read access to fields.
- **Setters:** `setName()`, `setBranch()`, `setSemester()`, `setAge()`, `setMobileNumber()` — allow controlled updates (roll number has no setter since it acts as a primary key and should never change).
- **`toString()`:** Overridden to print a student's details as a neatly formatted row.

This class demonstrates **Encapsulation** — fields are private, and access is only possible through public methods.

### 5.2 `InvalidStudentDataException.java`
A custom checked exception, extending `Exception`, used to signal validation failures (e.g., invalid age, duplicate roll number). Demonstrates how a project can define its **own exception types** rather than relying only on built-in ones.

### 5.3 `StudentService.java`
Contains all business logic and acts as the "service layer" between the UI (`Main.java`) and the data (`Student.java`).

- **`studentList` (ArrayList\<Student\>):** in-memory storage for all student records.
- **`validateUniqueRoll(rollNumber)`:** ensures no duplicate roll number exists.
- **`validateName(name)`:** ensures the name is not empty/blank.
- **`validateAge(age)`:** ensures age is between 16 and 35.
- **`validateMobile(mobile)`:** ensures the mobile number is exactly 10 digits using a regular expression.
- **`addStudent(...)`:** validates and adds a new student to the list; throws `InvalidStudentDataException` on failure.
- **`getAllStudents()`:** returns the full list of students for display.
- **`searchByRoll(rollNumber)`:** linearly searches the list and returns the matching `Student`, or `null` if not found.
- **`updateStudent(...)`:** finds a student by roll number, validates new data, and updates the existing object's fields.
- **`deleteStudent(rollNumber)`:** finds and removes a student from the list.
- **`isEmpty()`:** utility method to check if any records exist.

### 5.4 `Main.java`
The entry point of the application; handles only user interaction (menu display, input reading, output printing) and delegates all logic to `StudentService`.

- **`main(String[] args)`:** runs the menu loop until the user selects Exit.
- **`printMenu()`:** displays the six menu options.
- **`addStudent()`:** collects input from the user and calls `service.addStudent()`, catching `InvalidStudentDataException` if validation fails.
- **`displayAllStudents()`:** calls `service.getAllStudents()` and prints each record in a table.
- **`searchStudent()`:** asks for a roll number and calls `service.searchByRoll()`.
- **`updateStudent()`:** asks for a roll number and new details, then calls `service.updateStudent()`.
- **`deleteStudent()`:** asks for a roll number and calls `service.deleteStudent()`.
- **`readInt(String prompt)`:** a helper method that safely reads an integer, catching `InputMismatchException` if the user types non-numeric text, so the program never crashes on bad input.

---

## 6. How to Compile and Run

Make sure the JDK (Java Development Kit) is installed. Then, from inside the `StudentManagementSystem` folder, run:

```bash
# Step 1: Compile all Java files
javac *.java

# Step 2: Run the program
java Main
```

You will see the menu appear in the console, and you can enter a number (1–6) to choose an operation.

---

## 7. Sample Input and Output

Below is a real sample run of the program (actual output produced by executing the compiled program).

### 7.1 Main Menu

```
===================================================
           STUDENT MANAGEMENT SYSTEM
===================================================
1. Add Student
2. Display All Students
3. Search Student by Roll Number
4. Update Student Details
5. Delete Student
6. Exit
===================================================
Enter your choice:
```

### 7.2 Option 1 — Add Student (valid data)

**Input:**
```
1
101
Aman Sharma
CSE
4
20
9876543210
```

**Output:**
```
--- Add New Student ---
Enter Roll Number: Enter Name: Enter Branch: Enter Semester: Enter Age: Enter Mobile Number (10 digits):
Student added successfully!
```

### 7.3 Option 1 — Add Student (invalid age, validation triggered)

**Input:**
```
1
103
Rohit Kumar
CSE
4
40
9988776655
```

**Output:**
```
--- Add New Student ---
Enter Roll Number: Enter Name: Enter Branch: Enter Semester: Enter Age: Enter Mobile Number (10 digits):
Error: Age should be between 16 and 35.
```

### 7.4 Option 2 — Display All Students

**Output:**
```
--- All Students ---
Roll   | Name            | Branch     | Sem | Age | Mobile
-------------------------------------------------------------
101    | Aman Sharma     | CSE        | 4   | 20  | 9876543210
102    | Priya Verma     | CSE        | 4   | 19  | 9123456780
```

### 7.5 Option 3 — Search Student by Roll Number

**Input:**
```
3
101
```

**Output:**
```
--- Search Student ---
Enter Roll Number to search: Student Found:
Roll   | Name            | Branch     | Sem | Age | Mobile
-------------------------------------------------------------
101    | Aman Sharma     | CSE        | 4   | 20  | 9876543210
```

### 7.6 Option 4 — Update Student Details

**Input:**
```
4
102
Priya Verma Singh
CSE
5
20
9123456781
```

**Output:**
```
--- Update Student Details ---
Enter Roll Number to update: Enter New Name: Enter New Branch: Enter New Semester: Enter New Age: Enter New Mobile Number (10 digits):
Student details updated successfully!
```

### 7.7 Option 5 — Delete Student

**Input:**
```
5
101
```

**Output:**
```
--- Delete Student ---
Enter Roll Number to delete:
Student deleted successfully!
```

### 7.8 Option 6 — Exit

**Output:**
```
Thank you for using Student Management System. Goodbye!
```

---

## 8. Git Commands Used

The following Git workflow was used to version-control and publish this project to GitHub:

```bash
# 1. Initialize a new Git repository
git init

# 2. Check the current status of the working directory
git status

# 3. Stage all project files
git add .

# 4. Commit the staged files with a message
git commit -m "Initial commit"

# 5. Create a new feature branch
git branch feature-update

# 6. Switch to the feature branch
git checkout feature-update

# --- A small change was made here, e.g. adding the update-student feature ---

# 7. Stage the changed files
git add .

# 8. Commit the change on the feature branch
git commit -m "Added update feature"

# 9. Switch back to the main branch
git checkout main

# 10. Merge the feature branch into main
git merge feature-update

# 11. Link the local repository to a remote GitHub repository
git remote add origin <repository_url>

# 12. Push the main branch to GitHub and set it as upstream
git push -u origin main
```

---

## 9. Author

Submitted as part of the B.Tech CSE 4th Semester Software Development course assignment.