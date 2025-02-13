/*
 * Collections.sort(all); //comparable
 * Collections.sort(all, new AgeComparator()); //compare(01, 02)
 * 
 * Comparable - its with the entity class
 *            - compareTo( T another)
 *            - java.lang
 * 
 * Comparator - external to the entity class
 *            - compare(T o1, T o2)
 *            - java.util
 */
import java.util.*;

public class Test {
    public static void printAll(List<Person> pList) {
        for (Person p : pList) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        List<Person> all = new ArrayList<>();

        all.add(new Person(13, "Apple"));
        all.add(new Person(12, "Durian"));
        all.add(new Person(14, "Banana"));
        
        Collections.sort(all);
        printAll(all);
        System.out.println("-----");
        
        Collections.sort(all, Collections.reverseOrder());
        printAll(all);
    }
}
