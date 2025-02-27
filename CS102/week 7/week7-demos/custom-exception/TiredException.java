// Making it a checked exception
public class TiredException extends Exception{
    // private String message;

    public TiredException(String message) {
        super(message);
    }

    public TiredException(String message, Throwable e) {
        super(message, e);
    }

    public TiredException(Throwable e) {
        super(e);
    }
}
