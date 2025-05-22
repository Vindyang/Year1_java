/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2a {
   public static Map<Integer, Set<Character>> getCharFreq(String input) {
      Map<Integer, Set<Character>> result = new HashMap<>();
      if(input == null) throw new IllegalArgumentException("String cannot be null");
      if(input.length() == 0) return result;

      Map<Character, Integer> temp = new HashMap<>();      
      for(int i = 0; i < input.length(); i++){
         char key = input.charAt(i);
         int value = 1;
         if(temp.containsKey(key)) value = temp.get(key) + 1;
         temp.put(key, value);
      }

      for(Map.Entry<Character, Integer> entry : temp.entrySet()){
         Character key = entry.getKey();
         Integer value = entry.getValue();

         Set<Character> chrSet = new HashSet<>();
         if(result.containsKey(value)) chrSet = result.get(value);
         chrSet.add(key);
         result.put(value, chrSet);
      }

      return result;
   }
}
