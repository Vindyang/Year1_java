/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2b {
   public static String[][] getSequences(String[] arr) {
      if (arr == null)return null;

      if (arr.length == 0)return new String[0][0];

      if (arr.length == 1)return new String[][] { { arr[0] } };

      
      List<List<String>> outer = new ArrayList<>();
      List<String> inner = new ArrayList<>();      

      for(int i = 0; i < arr.length-1; i++){
         if(Integer.parseInt(arr[i], 16) <= Integer.parseInt(arr[i+1], 16)){
            inner.add(arr[i]);
         } else{
            inner.add(arr[i]);
            outer.add(inner);
            inner = new ArrayList<>();
         }


      }
      inner.add(arr[arr.length-1]);
      outer.add(inner);
      System.out.println(outer);

      String[][] result = new String[outer.size()][];
      for (int i = 0; i < outer.size(); i++) {
         List<String> row = outer.get(i);
         result[i] = row.toArray(new String[row.size()]);
      }

      return result;
   }
}
