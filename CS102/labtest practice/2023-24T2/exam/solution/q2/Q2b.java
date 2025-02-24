/*
 * Name    :
 * Email ID:
 */

import java.util.*;


class HexStringComparator implements Comparator<String> {

   @Override
   public int compare(String hex1, String hex2) {
      return Integer.compare(Integer.parseInt(hex1, 16), Integer.parseInt(hex2, 16));
   }

}

public class Q2b {
   public static String[][] getSequences(String[] arr) {
      if (arr == null)
         return null;

      if (arr.length == 0)
         return new String[0][0];

      if (arr.length == 1)
         return new String[][] { { arr[0] } };

      // arr's length 2 or more

      List<String> arrList = Arrays.asList(arr); // for convenient subList

      List<List<String>> list = new ArrayList<>();
      HexStringComparator hexCmptr = new HexStringComparator();
      int start = 0;

      for (int i = 1; i < arr.length; i++) {
         String prev = arr[i - 1];
         String cur = arr[i];

         if (hexCmptr.compare(prev, cur) > 0) {
            // cur < prev
            list.add(arrList.subList(start, i));
            start = i;
         }
      }
      list.add(arrList.subList(start, arr.length));

      // convert to 2D arrays
      String[][] result = new String[list.size()][];
      for (int i = 0; i < list.size(); i++) {
         List<String> row = list.get(i);
         result[i] = row.toArray(new String[row.size()]);
      }

      return result;
   }
}
