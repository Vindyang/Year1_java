import java.util.*;
/**
 * 1. Introduce the Map  as a lookup table. 
 * 2. Understand that keys are unique in a HashMap.
 * 3. Use the "more" Map methods:
 *      a. put(K, V)
 *      b. get(K)
 *      c. keySet()
 * 4. Other common Map methods
 *      a. entrySet()
 *      b. values()
 *      c. remove(K)
 *      d. isEmpty()
 *      e. containsKey(K), containsValue(V)
 * 5. Use Map.of to create an immutable map.
 */
public class Demo6 {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("apple", 2);
        map.put("orange", 3);
        map.put("apple", 3);
        // System.out.println(map);

        //to get all the keys
        Set<String> keys = map.keySet();
        for (String akey : keys) {
            // System.out.println(value);
            System.out.println(akey + map.get(akey));
        }

        Collection<Integer> values = map.values();
        for (int v : values) {
            System.out.println(v);
        }

        /*
         * public class Map
         * 
         */

        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        for (Map.Entry anEntry : entries) {
            System.out.println(anEntry.getKey() + " " + anEntry.getValue());
        }
    }
}
