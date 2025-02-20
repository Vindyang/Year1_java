/*
 * IndexOutOfBoundsException
 * Thrown when code uses an illegal index to access an ArrayList
 */

import java.util.ArrayList;
import java.util.List;

public class Demo3 {
    public static void main(String[] args) {
        List<String> values = new ArrayList<>();
        values.add("apple");
        System.out.println(values.get(-1)); // the first element in the list is 0. 
    }
}
