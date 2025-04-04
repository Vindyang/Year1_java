/*
 * https://docs.oracle.com/javase/8/docs/api/java/util/function/Predicate.html
 * 
 * @FunctionalInterface
 * public interface Predicate<T> {
 *     boolean test(T t);
 * }
 */
import java.util.*;
import java.util.stream.*;

public class FilterExample {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>(
                List.of(new Person("apple", 15, 'M'),
                        new Person("orange", 12, 'F'),
                        new Person("pear", 17, 'F'),
                        new Person("banana", 11, 'M'),
                        new Person("grape", 9, 'F'),
                        new Person("strawberry", 5, 'F')));

        System.out.println("Before:" + people);
        System.out.println("After :" + result);

    }
}
