// making it an unchecked exception
public class StressException extends RuntimeException{
    public StressException(String msg) {
        super(msg);
    }

    public StressException(String msg, Throwable cause) {
        // Throwable is for 
        super(msg, cause);
    }
}
