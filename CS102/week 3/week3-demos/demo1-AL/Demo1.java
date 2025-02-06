import java.util.*;

public class Demo1 {
    public static void main(String[] args) {
        // List<Person> container = new ArrayList<Person>();
        // List<Person> container = new ArrayList<>();
        // List container = new ArrayList<Person>();
        // List<> container = new ArrayList<Person>();
        // List<Person> container = new ArrayList<>();
        // List<Person> container = new ArrayList();
        // ArrayList<Person> container = new ArrayList<>();
        // container.add(new Person(1));

        //it cant be ArrayList<int> container = new ArrayList<>();
        ArrayList<Integer> container = new ArrayList<>();

        //BOXING
        container.add(Integer.valueOf(0));
        container.add(1);
        //container.add("apple");
        System.out.println(container.size());

        //UNBOXING
        int value = container.get(0).intValue();
        container.add(1);
        System.out.println(container.size());
    }
}