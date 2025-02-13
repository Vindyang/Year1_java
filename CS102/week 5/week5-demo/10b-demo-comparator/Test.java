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
        //dont need to put in the comparator to parameter because it is already in the class
        Collections.sort(all, new AgeComparator());
        printAll(all);
        System.out.println("-----");

        //sort
        Comparator<Person> cmp = new AgeComparator();
        Collections.sort(all, cmp.reversed());
        printAll(all);
        
    }
}
