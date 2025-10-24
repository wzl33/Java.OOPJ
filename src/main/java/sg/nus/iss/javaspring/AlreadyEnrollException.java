package sg.nus.iss.javaspring;

public class AlreadyEnrollException extends Exception {
    public AlreadyEnrollException() {
        super();
    }
    public AlreadyEnrollException(String message) {
        super(message);
    }

}
