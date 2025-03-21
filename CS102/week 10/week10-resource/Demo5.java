/*
 * 1. Use the following factory methods 
 *    a) Arrays.asList(varargs)
 *    b) List.of(varargs)
 */

import java.util.*;

public class Demo5 {
    public static void main(String[] args) {
        // TBD
        // List<String> aList = new ArrayList<>();
        // aList.add("apple");
        // aList.add("banana");
        // aList.add("cherry");

        List<String> aList = List.of("apple", "orange", "pear");
        // List<String> aList = new ArrayList<>(List.of("apple", "orange", "pear"));
        // aList.add("durian");
        // aList.set(0, "durian");
        System.out.println(aList);

        List<String> alternative = Arrays.asList("apple", "orange", "pear");
        // List<String> alternative = new ArrayList<>(Arrays.asList("apple", "orange", "pear"));
        alternative.set(0, "durian");
        // alternative.add("durian");
        System.out.println(alternative);
    }
}
