/*
 * In Java, function references are a shorthand notation for calling a method 
 * using a lambda expression. 
 * 
 * They are often used when you want to reference an existing method or 
 * constructor directly without needing to write the entire lambda expression body.
 * 
 * when to use:
 * 1. Make code more concise.
 * 2. Replace simple lambdas in streams (coming!)
 * 
 * Syntax: 
 *      object::instanceMethod
 */

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

class Demo {
    public void doSomething(String s) {
        System.out.println(s);
    }
}
public class InstanceExample {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "cherry");

        Demo instance = new Demo();
        /*
         * 
         * @FunctionalInterface
         * public interface Consumer<T> {
         *     void accept(T t); 
         * }
         */
        // for (String element : list) {
        //     System.out.println(element);
        // }

        // list.forEach(new Consumer<String>() {
        //     public void accept(String s) {
        //         System.out.println(s);
        //     }
        // }); 

        // can write into this form 
        //list.forEach(s -> System.out.println(s));

        // can also be written in this form
        // System.out <-- variable 
        list.forEach(System.out::println);
    }
}

