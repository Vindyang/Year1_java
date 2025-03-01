
public class InvalidTestException extends Exception{
    public InvalidTestException(String message) {
        super(message);
    }
    
    public InvalidTestException(String message, Throwable cause) {
        super(message, cause);
    }
}
