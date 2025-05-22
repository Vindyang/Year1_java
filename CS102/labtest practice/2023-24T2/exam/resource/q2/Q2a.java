/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2a {
   public static Map<Integer, Set<Character>> getCharFreq(String input) {
      if (input == null) {
         throw new IllegalArgumentException("String cannot be null");
      }

      Map<Integer, Set<Character>> result = new HashMap<>();

      if (input.isEmpty()) {
         return result;
      }

      if (input.length() == 1) {
         return result;
      }

      //split string by character
      char[] arr = new char[input.length()];

      for (int i = 0; i < input.length(); i++) {
         arr[i] = input.charAt(i);
      }

      Arrays.sort(arr);

      //initialize count
      int count = 1;
      //store current character
      char cur = arr[0];
      for (int i = 0; i < arr.length; i++) {
         if (cur == arr[i]) {
            count++;
         } else {
            addToMap(result, count, cur);

            count = 1;
            cur = arr[i];
         }

      }
      addToMap(result, count, cur);
      return result;
   }

   private static void addToMap(Map<Integer, Set<Character>> result, int count, char c) {
      Set<Character> charSet = result.get(count);

      if (charSet == null) {
         charSet = new HashSet<>();
      }

      charSet.add(c);
      result.put(count, charSet);
   }
}
