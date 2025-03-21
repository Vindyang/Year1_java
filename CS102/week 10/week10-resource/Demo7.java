/*
 * 1. learn the difference between TreeMap and HashMap.
 * 2. Use TreeMap when the order matters, otherwise use HashMap. 
 */
import java.util.*;

public class Demo7 {
    public static void main(String[] args) {
        {
            //unordered
            Map<String, Integer> map = new HashMap<>();
            map.put("apple", 3);
            map.put("orange", 2);
            map.put("pear", 1);
            System.out.println(map);
        }
        
        // TBC
        {
            //ordered
            Map<String,Integer> map = new TreeMap<>(Comparator.reverseOrder());
            map.put("apple", 3);
            map.put("orange", 2);
            map.put("pear", 1);
            // System.out.println(map);
            for (String akey : map.keySet()) {
                System.out.println(akey);
            }
            }
    }
}
