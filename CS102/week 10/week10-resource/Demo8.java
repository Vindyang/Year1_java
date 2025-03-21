/**
 * 1. Understand that a set is a collection that contains unique values.
 * 2. Understand the importance of overriding hashcode when using hashset/hashmap
 */
import java.util.*;

// class Person implements Comparable<Person>{
class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }
    
    public boolean equals(Object obj) {
        if (obj instanceof Person p) {
            return name.equals(p.name);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public int compareTo(Person another) {
        return name.compareTo(another.name);
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return name;
    }
}

class PersonComparator implements Comparator<Person> {
    public int compare (Person p1, Person p2) {
        return p1.getName().compareTo(p2.getName());
    }
}

public class Demo8 {
    public static void main(String[] args) {
        //HashSet/HashMap -> hashCode
        //TreeSet/TreeMap -> Comparator
        // Set<Person> set = new TreeSet<>();
        Set<Person> set = new TreeSet<>(new PersonComparator());
        set.add(new Person("apple"));
        set.add(new Person("orange"));
        set.add(new Person("pear"));
        set.add(new Person("pear"));
        System.out.println(set);       
        
        Person p1 = new Person("pear");
        Person p2 = new Person("pear");
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());
    }
}
