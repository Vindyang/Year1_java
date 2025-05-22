/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2a {
   public static Map<Integer, Set<Character>> getCharFreq(String s) {
      if (s == null)
         throw new IllegalArgumentException("String cannot be null");

      Map<Integer, Set<Character>> result = new HashMap<>();
      if (s.isEmpty())
         return result;

      if (s.length() == 1) {
         addToMap(result, 1, s.charAt(0));
         return result;
      }

      // split into characters
      char[] arr = new char[s.length()];
      for (int i = 0; i < s.length(); i++) {
         arr[i] = s.charAt(i);
      }

      // sort the characters
      Arrays.sort(arr);

      // loop through the characters to count and add to map
      int count = 1;
      char cur = arr[0]; // current character being tracked
      for (int i = 1; i < arr.length; i++) {
         if (arr[i] == cur) { 
            // this is same as current character being tracked
            count++;
         } else {
            // this is different from current character being tracked
            addToMap(result, count, cur);

            // track new character
            count = 1;
            cur = arr[i];
         }
      }

      // add for last character
      addToMap(result, count, cur);

      return result;
   }
   
   private static void addToMap(Map<Integer, Set<Character>> result, int count, char c) {
      Set<Character> charSet = result.get(count);
      if (charSet == null)
         charSet = new HashSet<>();
      charSet.add(c);
      result.put(count, charSet);
   }
}
