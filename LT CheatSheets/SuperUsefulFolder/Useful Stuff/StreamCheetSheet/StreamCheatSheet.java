import java.util.*;
import java.util.stream.Collectors;

public class StreamCheatSheet {
    public static void main(String[] args) {
        // Creating a list of strings
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");

        /*
         * 1. FILTER: Select elements that match a condition
         * Filters words that start with 'b'
         */
        words.stream()
             .filter(word -> word.startsWith("b"))
             .forEach(System.out::println); // Output: banana

        /*
         * 2. MAP: Transform elements
         * Converts all words to uppercase
         */
        words.stream()
             .map(String::toUpperCase)
             .forEach(System.out::println); // Output: APPLE, BANANA, CHERRY, DATE

        /*
         * 3. COLLECT: Collects stream elements into a new list
         * Converts all words to uppercase and stores in a new list
         */
        List<String> upperCaseWords = words.stream()
                                           .map(String::toUpperCase)
                                           .collect(Collectors.toList());

        /*
         * 4. ANYMATCH: Checks if any element matches the condition
         * Returns true if any word contains 'b'
         */
        boolean containsB = words.stream().anyMatch(word -> word.contains("b"));
        System.out.println(containsB); // Output: true

        /*
         * 5. ALLMATCH: Checks if all elements match the condition
         * Returns true if all words have length > 3
         */
        boolean allLongerThanThree = words.stream().allMatch(word -> word.length() > 3);
        System.out.println(allLongerThanThree); // Output: true

        /*
         * 6. NONE MATCH: Checks if no elements match the condition
         * Returns true if no word starts with 'z'
         */
        boolean noneStartWithZ = words.stream().noneMatch(word -> word.startsWith("z"));
        System.out.println(noneStartWithZ); // Output: true

        /*
         * 7. SORTED: Sorts elements in natural order
         * Sorts words alphabetically
         */
        words.stream()
             .sorted()
             .forEach(System.out::println); // Output: apple, banana, cherry, date

        /*
         * 8. COUNT: Counts elements in the stream
         * Counts words that contain the letter 'a'
         */
        long countA = words.stream()
                           .filter(word -> word.contains("a"))
                           .count();
        System.out.println(countA); // Output: 3 (apple, banana, date)

        /*
         * 9. FIND FIRST: Gets the first element (Optional)
         * Finds the first word in the stream
         */
        Optional<String> firstWord = words.stream().findFirst();
        firstWord.ifPresent(System.out::println); // Output: apple

        /*
         * 10. REDUCE: Performs a reduction operation
         * Concatenates all words into a single string
         */
        String concatenated = words.stream().reduce("", (a, b) -> a + " " + b);
        System.out.println(concatenated.trim()); // Output: apple banana cherry date

        /*
         * 11. PARALLEL STREAM: Enables parallel processing for efficiency
         * Converts stream to parallel stream for faster execution
         */
        words.parallelStream()
             .map(String::toUpperCase)
             .forEach(System.out::println); // Output may be unordered
    }
}
