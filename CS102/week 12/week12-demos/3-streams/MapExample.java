/**
 * https://docs.oracle.com/javase/8/docs/api/java/util/function/Function.html
 * @FunctionalInterface
 * public interface Function<T, R> {
 *     R apply(T t);
 * }
 */
import java.util.*;
import java.util.stream.*;

public class MapExample {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>(
                List.of(new Person("apple", 15, 'F'),
                        new Person("orange", 12, 'F'),
                        new Person("pear", 17, 'F'),
                        new Person("banana", 11, 'M'),
                        new Person("grape", 9, 'F'),
                        new Person("strawberry", 5, 'M')));
        
        System.out.println("Before:" + people);
      
        

    }
}
