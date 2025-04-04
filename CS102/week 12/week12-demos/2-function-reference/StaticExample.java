/*
 * object::instanceMethod
 * 
 * 
 */

import java.util.Arrays;
import java.util.List;

class Demo {
    public static void doSomething(String s) {
        System.out.println(s);
    }
}
public class StaticExample {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "cherry");

        list.forEach(/* ??? */); 
    }
}

