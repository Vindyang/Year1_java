import java.io.*;
public class Demo6 {
    // checked -> "throws XXException"
    // unchecked -> optional is used a lot in Java API
    // IllegalArgumentException is used a lot in Java API
    // https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html#ArrayList-int-
    public static void doX(int x) /* throws FileNotFoundException, ArithmeticException */ {
        if (x <= 0) {
            throw new FileNotFoundException ();
        }
        throw new ArithmeticException();
    }

    public static void main(String[] args) /* throws IllegalArgumentException */  {
        doX(2);
    }
}
