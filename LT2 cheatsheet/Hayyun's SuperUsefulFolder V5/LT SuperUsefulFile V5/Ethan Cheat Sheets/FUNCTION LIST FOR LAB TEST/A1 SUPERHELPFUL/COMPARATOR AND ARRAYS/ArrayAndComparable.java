import java.util.*;
import java.util.stream.Collectors;

public class ArrayAndComparable {
    public static void main(String[] args) {
        // ArrayList Methods
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        System.out.println("ArrayList: " + list);

        list.addAll(Arrays.asList("Date", "Elderberry"));
        System.out.println("After addAll: " + list);

        list.remove("Banana");
        System.out.println("After remove: " + list);

        list.set(1, "Blueberry");
        System.out.println("After set: " + list);

        System.out.println("Contains Apple? " + list.contains("Apple"));
        System.out.println("Size: " + list.size());

        list.clear();
        System.out.println("After clear: " + list);

        // Array Methods
        int[] numbers = {5, 3, 8, 1, 2};
        System.out.println("Array: " + Arrays.toString(numbers));

        int[] copiedArray = Arrays.copyOf(numbers, numbers.length);
        System.out.println("Copied array: " + Arrays.toString(copiedArray));

        Arrays.sort(numbers);
        System.out.println("Sorted array: " + Arrays.toString(numbers));

        int index = Arrays.binarySearch(numbers, 3);
        System.out.println("Index of 3: " + index);

        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 7);
        System.out.println("Filled array: " + Arrays.toString(filledArray));

        List<Integer> numList = Arrays.stream(numbers).boxed().collect(Collectors.toList());
        System.out.println("Array converted to List: " + numList);

        // Collections Methods
        Collections.shuffle(numList);
        System.out.println("Shuffled List: " + numList);

        Collections.sort(numList);
        System.out.println("Sorted List: " + numList);

        Collections.reverse(numList);
        System.out.println("Reversed List: " + numList);

        System.out.println("Max Element: " + Collections.max(numList));
        System.out.println("Min Element: " + Collections.min(numList));

        // Comparable Example
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));

        System.out.println("Before sorting: " + people);
        Collections.sort(people);
        System.out.println("After sorting: " + people);
    }
}

class Person implements Comparable<Person> {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Person other) {
        return Integer.compare(this.age, other.age);
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
