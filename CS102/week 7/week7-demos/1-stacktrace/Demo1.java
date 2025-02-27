// Use stack trace to pinpoint the source of a problem during debugging
import java.io.*;
import java.util.*;

public class Demo1 {
    public static void doZ() {
        doY();
    }

    public static void doY() {
        doX();
    }

    public static void doX() {
        try (Scanner sc = new Scanner (new File("abc.txt"))) {

        } catch (FileNotFoundException e) {
            // if do nothing, considered as "swallow the exception"
            // System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // doX();
         doY();
        // doZ();
    }
}
