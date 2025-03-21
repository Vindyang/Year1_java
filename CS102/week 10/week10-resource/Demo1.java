// 1. Learn to use Java Generics for type-checking.
// 2. Understand why you see "Recompile with -Xlint:unchecked for details." warnings.
// 3. Able to use the common list methods.
//    a) add(T)
//    b) size()
//    c) isEmpty()
// 4. Use wrapper classes & understand about autoboxing

import java.util.*;

public class Demo1 {
    public static void main(String[] args) {
        // List<String> container = new ArrayList<>();
        //cant use <int> but <Integer>
        List <Integer> container = new ArrayList<>();
        // List container = new ArrayList();  
        // container.add("string");
        container.add(1);
        int x = container.get(0);
        // container.add(12.3);
        System.out.println(container.size());
        System.out.println(container.isEmpty());
    }
}
