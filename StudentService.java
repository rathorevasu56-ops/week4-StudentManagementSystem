import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/*
 * StudentService.java
 * ---------------------------------------------------------
 * This class contains all the BUSINESS LOGIC of the project.
 * It is responsible for:
 *   - Storing all Student records in an ArrayList
 *   - Adding, searching, updating, and deleting students
 *   - Validating student data before it is stored
 *   - PERSISTING records to a file (students.txt) so data
 *     is not lost when the program is closed and reopened
 *
 * Keeping this logic separate from Main.java (which only
 * handles the menu / user interaction) demonstrates good
 * MODULAR DESIGN and SEPARATION OF CONCERNS - each class
 * has one clear responsibility.
 * ---------------------------------------------------------
 */
public class StudentService {

    // ArrayList used as the in-memory "database" of students.
    private ArrayList<Student> studentList;

    // Name of the file where student records are permanently stored.
    // It will be created automatically in the same folder as the program.
    private static final String FILE_NAME = "students.txt";

    // Constructor initializes the ArrayList and loads any
    // previously saved records from the file, if it exists.
    public StudentService() {
        studentList = new ArrayList<>();
        loadFromFile();
    }

    /*
     * ---------------- FILE PERSISTENCE METHODS ----------------
     * Records are stored as one line per student, with fields
     * separated by a comma (a simple CSV-style format):
     *   rollNumber,name,branch,semester,age,mobileNumber
     */

    // Reads students.txt (if it exists) and loads all records
    // into the ArrayList. Called once when the program starts.
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // No saved data yet - start with an empty list.
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // skip blank lines
                }
                String[] parts = line.split(",", -1);
                if (parts.length != 6) {
                    continue; // skip malformed lines instead of crashing
                }
                int rollNumber = Integer.parseInt(parts[0]);
                String name = parts[1];
                String branch = parts[2];
                int semester = Integer.parseInt(parts[3]);
                int age = Integer.parseInt(parts[4]);
                String mobile = parts[5];

                studentList.add(new Student(rollNumber, name, branch, semester, age, mobile));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Warning: Could not fully load saved data (" + e.getMessage() + ")");
        }
    }

    // Writes the entire current ArrayList back to students.txt,
    // overwriting the old file contents. Called after every
    // add, update, or delete so the file always matches memory.
    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : studentList) {
                writer.write(
                    s.getRollNumber() + "," +
                    s.getName() + "," +
                    s.getBranch() + "," +
                    s.getSemester() + "," +
                    s.getAge() + "," +
                    s.getMobileNumber()
                );
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not save data to file (" + e.getMessage() + ")");
        }
    }

    /*
     * ---------------- VALIDATION METHODS ----------------
     * Each method checks one rule and throws
     * InvalidStudentDataException if the rule is broken.
     */

    // Roll number must not already exist in the list.
    private void validateUniqueRoll(int rollNumber) throws InvalidStudentDataException {
        for (Student s : studentList) {
            if (s.getRollNumber() == rollNumber) {
                throw new InvalidStudentDataException(
                    "Roll Number " + rollNumber + " already exists. Roll number must be unique.");
            }
        }
    }

    // Name must not be empty or just blank spaces.
    private void validateName(String name) throws InvalidStudentDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidStudentDataException("Name should not be empty.");
        }
    }

    // Age must be between 16 and 35 (inclusive).
    private void validateAge(int age) throws InvalidStudentDataException {
        if (age < 16 || age > 35) {
            throw new InvalidStudentDataException("Age should be between 16 and 35.");
        }
    }

    // Mobile number must contain exactly 10 digits (numbers only).
    private void validateMobile(String mobile) throws InvalidStudentDataException {
        if (mobile == null || !mobile.matches("\\d{10}")) {
            throw new InvalidStudentDataException("Mobile Number should contain exactly 10 digits.");
        }
    }

    /*
     * ---------------- CORE OPERATIONS ----------------
     */

    // 1. Add a new student after validating all fields.
    public void addStudent(int rollNumber, String name, String branch, int semester, int age, String mobile)
            throws InvalidStudentDataException {

        // Run all validation checks first. If any one fails,
        // an exception is thrown and the student is NOT added.
        validateUniqueRoll(rollNumber);
        validateName(name);
        validateAge(age);
        validateMobile(mobile);

        Student student = new Student(rollNumber, name, branch, semester, age, mobile);
        studentList.add(student);
        saveToFile(); // persist the change immediately
    }

    // 2. Return the full list of students (used for displaying all records).
    public ArrayList<Student> getAllStudents() {
        return studentList;
    }

    // 3. Search for a student by roll number.
    // Returns the Student object if found, otherwise returns null.
    public Student searchByRoll(int rollNumber) {
        for (Student s : studentList) {
            if (s.getRollNumber() == rollNumber) {
                return s;
            }
        }
        return null; // not found
    }

    // 4. Update an existing student's details.
    // Roll number itself cannot be changed, only the other fields.
    public boolean updateStudent(int rollNumber, String name, String branch, int semester, int age, String mobile)
            throws InvalidStudentDataException {

        Student student = searchByRoll(rollNumber);
        if (student == null) {
            return false; // student not found, nothing to update
        }

        // Validate the new values before applying them.
        validateName(name);
        validateAge(age);
        validateMobile(mobile);

        student.setName(name);
        student.setBranch(branch);
        student.setSemester(semester);
        student.setAge(age);
        student.setMobileNumber(mobile);

        saveToFile(); // persist the change immediately
        return true;
    }

    // 5. Delete a student by roll number.
    // Returns true if a student was found and removed, false otherwise.
    public boolean deleteStudent(int rollNumber) {
        Student student = searchByRoll(rollNumber);
        if (student == null) {
            return false;
        }
        studentList.remove(student);
        saveToFile(); // persist the change immediately
        return true;
    }

    // Utility method to check whether any records exist.
    public boolean isEmpty() {
        return studentList.isEmpty();
    }
}