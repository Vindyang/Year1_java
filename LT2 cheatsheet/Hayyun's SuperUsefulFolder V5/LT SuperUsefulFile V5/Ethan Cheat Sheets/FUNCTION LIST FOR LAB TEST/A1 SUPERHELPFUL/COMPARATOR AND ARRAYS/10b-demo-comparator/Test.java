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

        // sort
        // Comparator<Person> cmp = new AgeComparator();
        // Collections.sort(all, cmp); // from lowest to highest
        Collections.sort(all, new NameAgeComparator());
        printAll(all);
        System.out.println("-----");

        // // sort 
        // Collections.sort(all, cmp.reversed()); // to reverse the list
        // printAll(all);
        
    }
}
