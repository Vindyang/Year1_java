/*
 * 1. Learn the enhanced for loop (aka for-each loop)
 * 2. when to use for-each vs for loop
 */ 

import java.util.*;

public class Demo2 {
    public static void main(String[] args) {
        { // Method 1: using a for loop
            List<String> aList = new ArrayList<>();
            aList.add("apple");
            aList.add("orange");
            aList.add("pear");

            for (int i = 0; i < aList.size(); i++) {
                System.out.println(aList.get(i));
            }
            System.out.println("-------");
        }

        { // Method 1: using a for-each loop
            List<String> aList = new ArrayList<>();
            aList.add("apple");
            aList.add("orange");
            aList.add("pear");

            //for (E e: Iterable)
            for (String s : aList) {
                System.out.println(s);
            }
            System.out.println("-------");
        }
        //for-each: preferred way (first -> last)
        //for     : subset or last -> first, need the loop counter
        //Iterator: remove things

        { // Method 3: using an Iterator
            List<String> aList = new ArrayList<>();
            aList.add("apple");
            aList.add("orange");
            aList.add("pear");

            // TBD
            //can use <String> to specify the type and avoid casting
            Iterator<String> iter = aList.iterator();
            while(iter.hasNext()) {
                //need to cast to String as the default iterator return <E> (element)
                // String value = (String) iter.next();
                String value = iter.next();
                System.out.println(value);
            }
            System.out.println("-------");
        }
    }
}