import java.util.*;

public class ComparatorCheatSheet {
    public static void main(String[] args) {
        // 1. Simple class to sort
        class Person {
            String name;
            int age;
            Person(String name, int age) {
                this.name = name;
                this.age = age;
            }
            @Override
            public String toString() {
                return name + " (" + age + ")";
            }
        }

        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));

        // 2. Sort using Comparator (by age)
        people.sort(new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return Integer.compare(p1.age, p2.age);
            }
        });
        System.out.println("Sorted by age: " + people);

        // 3. Sort using Comparator (by name)
        people.sort(new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return p1.name.compareTo(p2.name);
            }
        });
        System.out.println("Sorted by name: " + people);

        // 4. Sort using Lambda (shorter way)
        people.sort((p1, p2) -> Integer.compare(p1.age, p2.age));
        System.out.println("Sorted by age (lambda): " + people);

        people.sort((p1, p2) -> p1.name.compareTo(p2.name));
        System.out.println("Sorted by name (lambda): " + people);
        /*
         *                      Works too 
         * 
         *  Collections.sort(list, Comparator.comparing(Person::getName));
         *  list.sort(Comparator.comparing(Person::getName));
         */

        // 5. Reverse order
        people.sort(Comparator.comparing(p -> p.age, Comparator.reverseOrder()));
        System.out.println("Sorted by age (descending): " + people);

        // 6. Useful Comparator Methods
        /*
         Comparator.comparing(keyExtractor)           -> Compare by a field
         Comparator.comparing(keyExtractor, comparator) -> Compare with custom rule
         Comparator.reverseOrder()                    -> Reverse comparator
         Collections.reverseOrder()                   -> Reverse default ordering
        */
    }
}
