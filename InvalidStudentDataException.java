/*
 * InvalidStudentDataException.java
 * ---------------------------------------------------------
 * A custom (user-defined) checked exception class.
 *
 * This demonstrates EXCEPTION HANDLING and shows how a
 * beginner project can create its own exception type instead
 * of only relying on Java's built-in exceptions.
 *
 * It is thrown whenever student data fails validation rules,
 * for example:
 *   - Empty name
 *   - Age not between 16 and 35
 *   - Mobile number not exactly 10 digits
 *   - Duplicate roll number
 * ---------------------------------------------------------
 */
public class InvalidStudentDataException extends Exception {

    // Constructor simply passes the error message to the
    // parent Exception class using 'super'.
    public InvalidStudentDataException(String message) {
        super(message);
    }
}