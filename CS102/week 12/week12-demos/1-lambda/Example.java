import java.util.*;

public class Example {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>(
                List.of(new Person("apple", 15, 'M'),
                        new Person("orange", 12, 'F'),
                        new Person("pear", 17, 'M'),
                        new Person("banana", 11, 'F'),
                        new Person("grape", 9, 'F'),
                        new Person("strawberry", 5, 'F')));

        System.out.println("Before:" + people);
        // Collections.sort(people, new PersonComparator());
        // Collections.sort(people, /*new Comparator<Person>() { */
        //     /*public int compare */(/*Person */ p1, /*Person*/ p2) {
        //         return p1.getAge() - p2.getAge();
        //     }
        // });

        // if there is only 1 parameter 
        // x -> x * x

        // instead of 
        // (x) -> x * x

        // if curly brace must have a set of semicolon at the end
        // (x) -> {return x * x;}

        Collections.sort(people, (p1, p2) -> {return p1.getAge() - p2.getAge(); });
        // since only 1 statement can rewrite in this form
        Collections.sort(people, (p1, p2) ->  p1.getAge() - p2.getAge());
        System.out.println("After :" + people);
    }
}
