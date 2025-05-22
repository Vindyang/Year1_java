import java.util.*;

public class CollectionsExample {
    public static void main(String[] args) {
        // 1. min(), max(), frequency()
        List<Integer> numbers = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, null, 9, null));

        // Handle null safely using a comparator that considers nulls.
        Integer min = Collections.min(numbers, Comparator.nullsFirst(Comparator.naturalOrder()));
        Integer max = Collections.max(numbers, Comparator.nullsFirst(Comparator.naturalOrder()));
        int frequency = Collections.frequency(numbers, 1);

        System.out.println("Min: " + min); // Min: 1
        System.out.println("Max: " + max); // Max: 9
        System.out.println("Frequency of 1: " + frequency); // Frequency of 1: 2

        // 2. emptyList()
        List<String> emptyList = Collections.emptyList();
        System.out.println("Empty List: " + emptyList); // Empty List: []

        // 3. reverse()
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
        Collections.reverse(list);
        System.out.println("Reversed List: " + list); // Reversed List: [D, C, B, A]

        // 4. rotate()
        Collections.rotate(list, 2);
        System.out.println("Rotated List by 2: " + list); // Rotated List by 2: [B, A, D, C]

        // 5. copy()
        List<String> destination = new ArrayList<>(Arrays.asList("X", "Y", "Z", "W"));
        Collections.copy(destination, list);  // Copy the contents of list into destination
        System.out.println("Copied List: " + destination); // Copied List: [B, A, D, C]

        // 6. fill()
        Collections.fill(destination, "Filled");
        System.out.println("Filled List: " + destination); // Filled List: [Filled, Filled, Filled, Filled]

        // 7. addAll()
        List<String> newList = new ArrayList<>();
        Collections.addAll(newList, "Apple", "Banana", "Cherry");
        System.out.println("New List after addAll: " + newList); // New List after addAll: [Apple, Banana, Cherry]

        // 8. Custom Comparators Examples:

        // Custom Comparator to sort in ascending order (natural order for Integers)
        List<Integer> numbersList = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2));
        numbersList.sort(Comparator.naturalOrder());
        System.out.println("Sorted in Ascending Order: " + numbersList); // Sorted in Ascending Order: [1, 1, 2, 3, 4, 5, 9]

        // Custom Comparator to sort in descending order (reverse order for Integers)
        numbersList.sort(Comparator.reverseOrder());
        System.out.println("Sorted in Descending Order: " + numbersList); // Sorted in Descending Order: [9, 5, 4, 3, 2, 1, 1]

        // Custom Comparator to sort Strings by length
        List<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry", "Kiwi"));
        fruits.sort(Comparator.comparingInt(String::length));
        System.out.println("Sorted by String Length: " + fruits); // Sorted by String Length: [Kiwi, Apple, Banana, Cherry]

        // Custom Comparator to sort Strings in reverse length order
        fruits.sort(Comparator.comparingInt(String::length).reversed());
        System.out.println("Sorted by Reverse String Length: " + fruits); // Sorted by Reverse String Length: [Banana, Cherry, Apple, Kiwi]
        
        // Custom Comparator to sort by the second character of a string
        fruits.sort(Comparator.comparingInt(fruit -> fruit.charAt(1)));
        System.out.println("Sorted by Second Character of String: " + fruits); // Sorted by Second Character of String: [Apple, Banana, Cherry, Kiwi]
    }
}
