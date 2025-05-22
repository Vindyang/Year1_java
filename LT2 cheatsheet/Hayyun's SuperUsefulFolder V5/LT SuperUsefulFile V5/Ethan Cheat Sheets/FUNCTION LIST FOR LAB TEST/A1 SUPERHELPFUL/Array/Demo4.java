/*
 * 1. Converting Arrays to ArrayList
 */

import java.util.Arrays;
import java.util.List;

public class Demo4 {
    public static void main(String[] args) {
        // array to list
        {
            String[] values = {"apple", "orange", "pear"};
            List<String> aList = List.of(values);
            System.out.println(aList);

        }
        // list to array
        {
            List<String> values = List.of("apple", "orange", "pear");
            // String[] arr = new String[values.size()];
            // values.toArray(arr);
            String[] arr = values.toArray(new String [values.size()]);
            String [] ret = values.toArray(arr);
            System.out.println(arr == ret); // they point to the same array

            String[] arr2 = new String[0];
            String [] ret2 = values.toArray(arr2); // size 0 is too small so they auto create a new array
            System.out.println(Arrays.toString(ret2));
            System.out.println(arr2 == ret2); // false
        }

    }
}
