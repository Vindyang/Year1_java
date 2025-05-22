import java.util.*;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        
        // put()
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        System.out.println("After put: " + map); // {A=1, B=2, C=3}
        
        // putAll()
        HashMap<String, Integer> map2 = new HashMap<>();
        map2.put("D", 4);
        map2.put("E", 5);
        map.putAll(map2);
        System.out.println("After putAll: " + map); // {A=1, B=2, C=3, D=4, E=5}
        
        // putIfAbsent()
        map.putIfAbsent("A", 100);
        map.putIfAbsent("F", 6);
        System.out.println("After putIfAbsent: " + map); // {A=1, B=2, C=3, D=4, E=5, F=6}
        
        // get()
        System.out.println("Value of A: " + map.get("A")); // 1
        
        // getOrDefault()
        System.out.println("Value of Z: " + map.getOrDefault("Z", -1)); // -1
        
        // containsKey()
        System.out.println("Contains key 'B': " + map.containsKey("B")); // true
        
        // containsValue()
        System.out.println("Contains value 3: " + map.containsValue(3)); // true
        
        // compute()
        map.compute("A", (k, v) -> v == null ? 10 : v * 2);
        System.out.println("After compute: " + map); // {A=2, B=2, C=3, D=4, E=5, F=6}
        
        // computeIfAbsent()
        map.computeIfAbsent("G", k -> 7);
        System.out.println("After computeIfAbsent: " + map); // {A=2, B=2, C=3, D=4, E=5, F=6, G=7}
        
        // computeIfPresent()
        map.computeIfPresent("B", (k, v) -> v * 3);
        System.out.println("After computeIfPresent: " + map); // {A=2, B=6, C=3, D=4, E=5, F=6, G=7}
        
        // merge()
        map.merge("C", 10, Integer::sum);
        System.out.println("After merge: " + map); // {A=2, B=6, C=13, D=4, E=5, F=6, G=7}
        
        // replace()
        map.replace("D", 40);
        System.out.println("After replace: " + map); // {A=2, B=6, C=13, D=40, E=5, F=6, G=7}
        
        // replaceAll()
        map.replaceAll((k, v) -> v + 1);
        System.out.println("After replaceAll: " + map); // {A=3, B=7, C=14, D=41, E=6, F=7, G=8}
        
        // remove()
        map.remove("E");
        System.out.println("After remove: " + map); // {A=3, B=7, C=14, D=41, F=7, G=8}
        
        // size()
        System.out.println("Size: " + map.size()); // 6
        
        // isEmpty()
        System.out.println("Is empty: " + map.isEmpty()); // false
        
        // values()
        System.out.println("Values: " + map.values()); // [3, 7, 14, 41, 7, 8]
        
        // keySet()
        System.out.println("Keys: " + map.keySet()); // [A, B, C, D, F, G]
        
        // entrySet()
        System.out.println("Entries: " + map.entrySet()); // [A=3, B=7, C=14, D=41, F=7, G=8]
        
        // forEach()
        System.out.print("forEach: ");
        map.forEach((k, v) -> System.out.print(k + "=" + v + " "));
        System.out.println();
        
        // clone()
        HashMap<String, Integer> clonedMap = (HashMap<String, Integer>) map.clone();
        System.out.println("Cloned map: " + clonedMap);
        
        // clear()
        map.clear();
        System.out.println("After clear: " + map); // {}
    }
}
