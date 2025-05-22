import java.util.*;

public class NameAgeComparator implements Comparator<Person>{
    public int compare(Person o1, Person o2) {
        int cmp = o1.getName().compareTo(o2.getName());

        if (cmp != 0) {
            return cmp;
        }
        return o1.getAge() - o2.getAge();
    }


}