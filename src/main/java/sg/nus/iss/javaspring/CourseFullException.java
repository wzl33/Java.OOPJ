package sg.nus.iss.javaspring;

public class CourseFullException extends Exception {
    public CourseFullException() {
        super();
    }
    public CourseFullException(String message) {
        super(message);
    }
}
