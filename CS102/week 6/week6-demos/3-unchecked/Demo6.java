/*
 * IllegalArgumentException
 * Thrown by the programmer to indicate that a method has
 * been passed an illegal or inappropriate argument
 */

import java.util.ArrayList;
import java.util.List;

public class Demo6 {
    public static void main(String[] args) {
        // read the API for the constructor of ArrayList
        // https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html
        List<String> values = new ArrayList<>(-1);
        values.add("apple");
        System.out.println(values);
    }
}
