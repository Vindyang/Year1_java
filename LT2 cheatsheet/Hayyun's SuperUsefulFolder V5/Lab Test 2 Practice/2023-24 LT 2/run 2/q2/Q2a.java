/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2a {
   public static Map<Integer, Set<Character>> getCharFreq(String input) {
      Map<Integer, Set<Character>> result = new HashMap<>();

      if(input == null) throw new IllegalArgumentException("String cannot be null");
      if(input == "") return result;

      Map<Character, Integer> temp = new HashMap<>();
      char[] chrList = input.toCharArray();
      for(Character chr : chrList){
         if(!temp.containsKey(chr)){
            temp.put(chr, 1);
         }else{
            int count = temp.get(chr);
            temp.put(chr, ++count);
         }
      }

      for(Map.Entry<Character, Integer> entry : temp.entrySet()){
         Character key = entry.getKey();
         Integer value = entry.getValue();
         Set<Character> chrSet = new HashSet<>();

         if(result.containsKey(value)){
            chrSet = result.get(value);
         }
         
         chrSet.add(key);
         result.put(value, chrSet);


      }

      return result;
   }
}
