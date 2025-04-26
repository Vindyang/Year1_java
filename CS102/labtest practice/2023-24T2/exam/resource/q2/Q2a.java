/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2a {
   public static Map<Integer, Set<Character>> getCharFreq(String input) {
      Map<Integer, Set<Character>> result = new HashMap<>();

      if (input == null) {
         throw new IllegalArgumentException("String cannot be null");
      };
     
      if (input.isEmpty()) {
         return result;
      }

      for (int i = 0; i < input.length(); i++) {
         char currentChar = input.charAt(i);

         boolean alreadyAdded = false;
         for (Integer key : result.keySet()) {
            Set<Character> charSet = result.get(key);
            for (Character c : charSet) {
               if (c == currentChar) {
                  alreadyAdded = true; 
                  break;
               }
            }
            if (alreadyAdded) break;
         }
         if (alreadyAdded) {
            continue;
         }

         int count = 0;
         for (int j = 0; j < input.length(); j++) {
            if (input.charAt(j) == currentChar) {
               count++;
            }
         }

         boolean found = false;
            for (Integer freq : result.keySet()) {
                if (freq == count) {
                    result.get(freq).add(currentChar);
                    found = true;
                    break;
                }
            }

            // If not found, create a new set for that frequency
            if (!found) {
                Set<Character> newSet = new HashSet<>();
                newSet.add(currentChar);
                result.put(count, newSet);
            }
        }

        return result;
   }
}
