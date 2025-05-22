/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2a {
   public static Map<Integer, Set<Character>> getCharFreq(String input) {
      Map<Character, Integer> temp = new HashMap<>();
      Map<Integer, Set<Character>> result = new HashMap<>();

      if(input == null) throw new IllegalArgumentException("String cannot be null");
      if(input.equals("")) return result;

      System.out.println(input);

      char[] chrList = input.toCharArray();
      for(char chr : chrList){
         int value = 1;
         if(temp.containsKey(chr)){
            value = temp.get(chr) + 1;
         }
         temp.put(chr, value);
      }

      //System.out.println(temp);
      for(Map.Entry<Character,Integer> entry : temp.entrySet()){
         Character key = entry.getKey();
         Integer value = entry.getValue();
         Set<Character> chrSet = new HashSet<>();

         if(result.containsKey(value)){
            chrSet = result.get(value);
            chrSet.add(key);
            result.put(value, chrSet);
         }else{
            chrSet = new HashSet<>();
            chrSet.add(key);
         }
         result.put(value, chrSet);


      }

      return result;
   }
}
