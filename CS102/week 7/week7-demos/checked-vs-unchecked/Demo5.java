import java.io.FileNotFoundException;

public class Demo5 {
    // IllegalArgumentException is used a lot in Java API
    // https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html#ArrayList-int-
    public static void doX(int x) throws FileNotFoundException {
        if (x <= 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void main(String[] args) /* throws IllegalArgumentException */  {
        try {
            doX(3);
        } catch(FileNotFoundException e) {

        }
    }
}
