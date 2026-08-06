/*
 * Student.java
 * ---------------------------------------------------------
 * This class represents a single Student entity.
 * It is a simple JavaBean-style class (also called a POJO -
 * Plain Old Java Object) that only stores data and provides
 * getters/setters to access or modify that data.
 *
 * This demonstrates the OOP concept of ENCAPSULATION:
 * - All fields are marked 'private' so they cannot be
 *   accessed directly from outside the class.
 * - Public getter and setter methods are provided to
 *   safely read and update the values.
 * ---------------------------------------------------------
 */
public class Student {

    // ----------- Private fields (data hiding) -----------
    private int rollNumber;
    private String name;
    private String branch;
    private int semester;
    private int age;
    private String mobileNumber;

    // ----------- Constructor -----------
    // Used to create a new Student object with all details filled in one go.
    public Student(int rollNumber, String name, String branch, int semester, int age, String mobileNumber) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
        this.age = age;
        this.mobileNumber = mobileNumber;
    }

    // ----------- Getters -----------
    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getSemester() {
        return semester;
    }

    public int getAge() {
        return age;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    // ----------- Setters -----------
    // Note: rollNumber has no setter because it should not change
    // once a student record is created (it acts like a primary key).
    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    // ----------- Display helper -----------
    // toString() is overridden so that we get a nicely formatted
    // single-line representation whenever we print a Student object.
    @Override
    public String toString() {
        return String.format(
            "%-6d | %-15s | %-10s | %-3d | %-3d | %-10s",
            rollNumber, name, branch, semester, age, mobileNumber
        );
    }
}