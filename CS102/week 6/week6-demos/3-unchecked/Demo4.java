/*
 * ClassCastException 
 * Thrown when an attempt is made to cast an object to a class of 
 * which it is not an instance
 */
import java.util.*;

public class Demo4 {
    public static void main(String[] args) {
        Object o = new ArrayList<String>();
        String s = (String) o;
    }
}
