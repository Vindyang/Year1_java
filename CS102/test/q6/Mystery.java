import java.util.*;
public class Mystery {
    public static void main(String[] args) {
        
        String s = "apple";
        s.trim();

        Map<String, Integer> map = new HashMap<String,Integer>();
        map.put("apple", 1);
        map.put(new String("apple"), 2);
        map.put(" apple", 3); 
        map.put("app ".trim() + " le".trim(), 4);
        map.put(s, 5);
        System.out.print(map.size());
        System.out.println(map.get("apple"));
    }
}