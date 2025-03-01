import java.util.*;
import java.util.stream.*;

public class ArrayListCheatSheet {
    public static void main(String[] args) {
        // 1. String Array Initialization
        String[] array = { "Apple", "Banana", "Cherry" };

        // 2. Convert Array to List
        List<String> list = new ArrayList<>(Arrays.asList(array));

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

        // result = Arrays.copyOf(result, result.length + 1);
        // result[result.length - 1] = num;

        // Alternative way to add into immutable array
    }
}
