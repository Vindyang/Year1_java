import java.util.*;
import java.util.stream.*;

public class ArrayListCheatSheet {
    public static void main(String[] args) {
        {
            // Example array
            String[] array = { "a", "b", "c" };

            // --- Array → List ---

            // 1. Fixed-size list backed by array
            List<String> list1 = Arrays.asList(array);
            // list1 is fixed-size (cannot add/remove elements)
            // list1 and array are linked: modifying one modifies the other

            // 2. Independent, mutable list
            List<String> list2 = new ArrayList<>(Arrays.asList(array));
            // list2 is fully mutable (can add/remove freely)
            // list2 is independent: changes do not affect original array

            // --- List → Array ---

            // Example list
            List<String> list = new ArrayList<>();
            list.add("a");
            list.add("b");
            list.add("c");

            // 3. Convert to array (mutable array, independent)
            String[] newArray = list.toArray(new String[0]);
            // Creates a new array
            // Modifying newArray does NOT affect list
        }



        
        // 1. String Array Initialization
        String[] array = { "Apple", "Banana", "Cherry" };

        // 2. Convert Array to List
        List<String> list = new ArrayList<>(Arrays.asList(array)); // --> mutable
        // List<String> list = Arrays.asList(MyList); --> Immutable --> Can change but
        // cannot add/remove

        // 3. Convert List back to Array
        String[] newArray = list.toArray(new String[0]);

        // 4. Sort an Array and List
        Arrays.sort(array);
        Collections.sort(list);

        // 5. Reverse an Array (Manual) and List
        List<String> reversedList = new ArrayList<>(list);
        Collections.reverse(reversedList);

        // 6. Check if Contains Value
        boolean containsBanana = list.contains("Banana");

        // 7. Copy an Array and List
        String[] copiedArray = Arrays.copyOf(array, array.length);
        List<String> copiedList = new ArrayList<>(list);

        // 8. Remove Duplicates from Array and List
        String[] uniqueArray = Arrays.stream(array).distinct().toArray(String[]::new);
        List<String> uniqueList = new ArrayList<>(new HashSet<>(list));

        // 9. Find Max and Min
        String maxList = Collections.max(list);
        String minList = Collections.min(list);

        // 10. Convert Array and List to String
        String arrayString = Arrays.toString(array);
        String listString = list.toString();

        // 11. Shuffle Elements in a List
        List<String> shuffledList = new ArrayList<>(list);
        Collections.shuffle(shuffledList);

        // 12. Fill an Array with a Value
        String[] filledArray = new String[5];
        Arrays.fill(filledArray, "Default");

        // 13. Sum of an Integer Array (Using Streams)
        int[] numbers = { 1, 2, 3, 4, 5 };
        int sum = Arrays.stream(numbers).sum();

        // Print Outputs
        System.out.println("Sorted Array: " + Arrays.toString(array));
        System.out.println("Sorted List: " + list);
        System.out.println("Reversed List: " + reversedList);
        System.out.println("Contains 'Banana': " + containsBanana);
        System.out.println("Copied Array: " + Arrays.toString(copiedArray));
        System.out.println("Copied List: " + copiedList);
        System.out.println("Unique Array: " + Arrays.toString(uniqueArray));
        System.out.println("Unique List: " + uniqueList);
        System.out.println("Max Element: " + maxList);
        System.out.println("Min Element: " + minList);
        System.out.println("Array as String: " + arrayString);
        System.out.println("List as String: " + listString);
        System.out.println("Shuffled List: " + shuffledList);
        System.out.println("Filled Array: " + Arrays.toString(filledArray));
        System.out.println("Sum of Numbers: " + sum);
    }
}
