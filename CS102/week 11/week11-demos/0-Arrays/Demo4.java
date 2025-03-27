/*
 * 1. Converting Arrays to ArrayList
 */

import java.util.List;
import java.util.*;

public class Demo4 {
    public static void main(String[] args) {
        // array to list
        {
            String[] values = {"apple", "orange", "pear"};
            List<String> aList = Arrays.asList(values);
            System.out.println(aList);
        }
        // list to array
        {
            List<String> values = List.of("apple", "orange", "pear");
            //wrong format cant just cast this way
            // Object[] arr = values.toArray();
            // String[] strArr = (String[])arr;
            String[] arr = new String[values.size()];
            String[] result = values.toArray(arr);
            // String[] arr = values.toArray(new String[values.size()]);
            System.out.println(arr == result);
            System.out.println(Arrays.toString(result));
            System.out.println(Arrays.toString(arr));

            String[] result2 = values.toArray(new String[0]);
        }

    }
}
