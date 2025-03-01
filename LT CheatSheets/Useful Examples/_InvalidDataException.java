
import java.util.*;

public class _InvalidDataException extends Exception{
    public _InvalidDataException(Throwable cause){
        super(cause.toString(), cause);
    }

    public static void main(String[] args) {
        try{
            String s = "hello";
        }catch(Throwable ex){
            ex.printStackTrace();
        }
    }
}
