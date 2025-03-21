/*
 * 1. Learn the different ways of removing elements.
 * 
 */
import java.util.*;

public class Demo3 {
    public static void main(String[] args) {
        { // Method 1: using remove method
            List<String> container = new ArrayList<>();
            container.add("apple");
            container.add("orange");
            container.add("orange");
            container.add("orange");
            container.add("orange");
            container.add("pear");

            // remove orange using remove method
            // TBD
            // for (int i = 0; i < container.size(); i++) {
            //     if (container.get(i).equals("orange")) {
            //         container.remove(i);
            //         i--;
            //     }
            // }

            //from backwards
            for (int i = container.size() - 1; i >= 0 ; i--) {
                if (container.get(i).equals("orange")) {
                    container.remove(i);
                }
            }
            System.out.println(container);
            System.out.println("-------");
        }
        { // Method 2: using iterator method
            List<String> container = new ArrayList<>();
            container.add("apple");
            container.add("orange");
            container.add("pear");           
            // TBD
            Iterator<String> iter = container.iterator();
            while (iter.hasNext()) {
                String value = iter.next();
                if (value.equals("orange")) {
                    iter.remove();
                } else {
                    //this will make the if function out of bound
                    System.out.println(value);
                }
            }
            System.out.println(container);
            System.out.println("-------");
        }

    }
}
