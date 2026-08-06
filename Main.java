import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Main.java
 * ---------------------------------------------------------
 * This is the ENTRY POINT of the Student Management System.
 * It is responsible only for:
 *   - Showing the menu to the user
 *   - Reading user input
 *   - Calling the appropriate method in StudentService
 *   - Displaying results / error messages back to the user
 *
 * All actual data handling and validation is delegated to
 * the StudentService class. This keeps Main.java clean and
 * focused purely on user interaction (this is the OOP idea
 * of SEPARATION OF CONCERNS).
 * ---------------------------------------------------------
 */
public class Main {

    // Scanner is created once and reused throughout the program.
    private static Scanner scanner = new Scanner(System.in);

    // Single StudentService object shared by the whole program,
    // since it holds the ArrayList that stores all student data.
    private static StudentService service = new StudentService();

    public static void main(String[] args) {

        boolean running = true;

        // The menu keeps repeating until the user selects "Exit".
        while (running) {
            printMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nThank you for using Student Management System. See you again!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }

    // Prints the main menu options.
    private static void printMenu() {
        System.out.println("\n===================================================");
        System.out.println("           STUDENT MANAGEMENT SYSTEM");
        System.out.println("===================================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by Roll Number");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("===================================================");
    }

    /*
     * ---------------- MENU OPTION 1 ----------------
     * Collects student details from the user and asks
     * StudentService to add the record after validation.
     */
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        int rollNumber = readInt("Enter Roll Number: ");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Branch: ");
        String branch = scanner.nextLine();
        int semester = readInt("Enter Semester: ");
        int age = readInt("Enter Age: ");
        System.out.print("Enter Mobile Number (10 digits): ");
        String mobile = scanner.nextLine();

        try {
            service.addStudent(rollNumber, name, branch, semester, age, mobile);
            System.out.println("\nStudent added successfully!");
        } catch (InvalidStudentDataException e) {
            // Handles validation errors raised by StudentService
            System.out.println("\nError: " + e.getMessage());
        }
    }

    /*
     * ---------------- MENU OPTION 2 ----------------
     * Displays every student currently stored in the ArrayList.
     */
    private static void displayAllStudents() {
        System.out.println("\n--- All Students ---");

        ArrayList<Student> students = service.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("Roll   | Name            | Branch     | Sem | Age | Mobile");
        System.out.println("-------------------------------------------------------------");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    /*
     * ---------------- MENU OPTION 3 ----------------
     * Searches for a student using their roll number.
     */
    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        int rollNumber = readInt("Enter Roll Number to search: ");

        Student student = service.searchByRoll(rollNumber);

        if (student == null) {
            System.out.println("No student found with Roll Number " + rollNumber);
        } else {
            System.out.println("Student Found:");
            System.out.println("Roll   | Name            | Branch     | Sem | Age | Mobile");
            System.out.println("-------------------------------------------------------------");
            System.out.println(student);
        }
    }

    /*
     * ---------------- MENU OPTION 4 ----------------
     * Updates the details of an existing student.
     */
    private static void updateStudent() {
        System.out.println("\n--- Update Student Details ---");
        int rollNumber = readInt("Enter Roll Number to update: ");

        // Check if student exists before asking for new details.
        if (service.searchByRoll(rollNumber) == null) {
            System.out.println("No student found with Roll Number " + rollNumber);
            return;
        }

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter New Branch: ");
        String branch = scanner.nextLine();
        int semester = readInt("Enter New Semester: ");
        int age = readInt("Enter New Age: ");
        System.out.print("Enter New Mobile Number (10 digits): ");
        String mobile = scanner.nextLine();

        try {
            boolean updated = service.updateStudent(rollNumber, name, branch, semester, age, mobile);
            if (updated) {
                System.out.println("\nStudent details updated successfully!");
            } else {
                System.out.println("\nUpdate failed. Student not found.");
            }
        } catch (InvalidStudentDataException e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }

    /*
     * ---------------- MENU OPTION 5 ----------------
     * Deletes a student record using roll number.
     */
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int rollNumber = readInt("Enter Roll Number to delete: ");

        boolean deleted = service.deleteStudent(rollNumber);

        if (deleted) {
            System.out.println("\nStudent deleted successfully!");
        } else {
            System.out.println("\nNo student found with Roll Number " + rollNumber);
        }
    }

    /*
     * ---------------- INPUT HELPER ----------------
     * Reads an integer safely from the console.
     * If the user enters something that is not a number,
     * an InputMismatchException is caught and the user is
     * asked to try again, instead of the program crashing.
     */
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); // consume the leftover newline character
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // clear the invalid input from the scanner buffer
            }
        }
    }
}