import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class SuperUsefulMap {
    public static void main(String[] args) {
        // 1. HashMap (No order)
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("apple", 3);
        hashMap.put("banana", 5);
        hashMap.put("cherry", 1);

        System.out.println("HashMap: " + hashMap);

        // 2. LinkedHashMap (Keeps insertion order)
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("apple", 3);
        linkedHashMap.put("banana", 5);
        linkedHashMap.put("cherry", 1);

        System.out.println("LinkedHashMap: " + linkedHashMap);

        // 3. TreeMap (Sorted by keys)
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("banana", 5);
        treeMap.put("cherry", 1);
        treeMap.put("apple", 3);

        System.out.println("TreeMap: " + treeMap);

        // 4. Common Useful Functions
        Map<String, Integer> map = new HashMap<>();
        map.put("cat", 2);
        map.put("dog", 5);

        System.out.println(map.get("cat")); // Get value for key
        System.out.println(map.containsKey("dog")); // Check if key exists
        System.out.println(map.containsValue(5)); // Check if value exists
        map.remove("cat"); // Remove key
        System.out.println(map.size()); // Get size
        map.clear(); // Clear all entries

        // 5. Looping through a Map
        Map<String, Integer> sample = new HashMap<>();
        sample.put("x", 1);
        sample.put("y", 2);
        sample.put("z", 3);

        // Loop through keys
        for (String key : sample.keySet()) {
            System.out.println("Key: " + key);
        }

        // Loop through values
        for (Integer value : sample.values()) {
            System.out.println("Value: " + value);
        }

        // Loop through key-value pairs
        for (Map.Entry<String, Integer> entry : sample.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // 6. Useful Map Interface Methods
        /*
         * put(key, value) -> add or update key
         * get(key) -> get value for key
         * remove(key) -> remove entry
         * containsKey(key) -> check if key exists
         * containsValue(value) -> check if value exists
         * keySet() -> set of all keys
         * values() -> collection of all values
         * entrySet() -> set of all key-value pairs
         * size() -> number of entries
         * clear() -> remove all entries
         */
    }
}