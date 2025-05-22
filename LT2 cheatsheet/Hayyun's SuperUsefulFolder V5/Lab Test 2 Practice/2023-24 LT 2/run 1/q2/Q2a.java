/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2a {
   public static Map<Integer, Set<Character>> getCharFreq(String input) {
      Map<Integer, Set<Character>> result = new HashMap<>();
      if(input == null) throw new IllegalArgumentException("String cannot be null");
      if(input.equals(""))return result;

      Map<Character, Integer> temp = new HashMap<>();
      char[] chrList = input.toCharArray();

      for(char c : chrList ){
         if(!temp.containsKey(c)){
            temp.put(c, 1);
         }else{
            int count = temp.get(c);
            temp.put(c, ++count);
         }
      }

      for(Map.Entry<Character, Integer> entry : temp.entrySet()){
         Character key = entry.getKey();
         Integer value = entry.getValue();
         Set<Character> chrSet = new HashSet<>();
         if(!result.containsKey(value)){
            chrSet.clear();
            chrSet.add(key);
            result.put(value, chrSet);
         } else{
            chrSet.clear();
            chrSet = result.get(value);
            chrSet.add(key);
            result.put(value, chrSet);
         }
      }





      return result;
   }
}
