import java.util.*;

public class USEFULMETHODS {
    public static void main(String[] args) {

        // -----------------------------
        // 🧠 Comparator.comparing()
        // -----------------------------
        List<String> names = Arrays.asList("Bob", "Elizabeth", "Amy");

        // Sort by length
        names.sort(Comparator.comparing(String::length));
        // Result: ["Bob", "Amy", "Elizabeth"]

        // -----------------------------
        // 🧠 Sorting Lists
        // -----------------------------
        List<Integer> numbers = Arrays.asList(5, 1, 3);

        // Ascending sort
        numbers.sort(Comparator.naturalOrder()); // [1, 3, 5]

        // Descending sort
        numbers.sort(Comparator.reverseOrder()); // [5, 3, 1]

        // -----------------------------
        // 🧠 Collections.min()
        // -----------------------------
        List<Integer> values = Arrays.asList(8, 3, 10);
        int minValue = Collections.min(values); // 3

        // With custom comparator
        List<String> moreNames = Arrays.asList("Alice", "Bob", "Charles");
        String shortestName = Collections.min(moreNames, Comparator.comparing(String::length)); // "Bob"

        // -----------------------------
        // 🧠 Map.getOrDefault()
        // -----------------------------
        Map<String, Integer> fruitCount = new HashMap<>();
        fruitCount.put("Apple", 5);

        int appleCount = fruitCount.getOrDefault("Apple", 0);    // 5
        int bananaCount = fruitCount.getOrDefault("Banana", 0);  // 0

        // -----------------------------
        // 🧠 Map.Entry.comparingByValue()
        // -----------------------------
        Map<String, Integer> tribeHorns = new HashMap<>();
        tribeHorns.put("North", 8);
        tribeHorns.put("East", 4);
        tribeHorns.put("West", 6);

        Map.Entry<String, Integer> minEntry = Collections.min(
            tribeHorns.entrySet(),
            Map.Entry.comparingByValue()
        );

        System.out.println(minEntry.getKey());   // "East"
        System.out.println(minEntry.getValue()); // 4
    }

    // -----------------------------
    // 🔧 Utility Methods
    // -----------------------------

    // Sort a list of strings by their length
    public static void sortByLength(List<String> list) {
        list.sort(Comparator.comparing(String::length));
    }

    // Get the minimum value from a map by its values
    public static <K, V extends Comparable<V>> V getMinValue(Map<K, V> map) {
        return Collections.min(map.entrySet(), Map.Entry.comparingByValue()).getValue();
    }

    // Get the value from a map or return a default if not present
    public static <K, V> V getOrDefault(Map<K, V> map, K key, V defaultValue) {
        return map.getOrDefault(key, defaultValue);
    }
}
