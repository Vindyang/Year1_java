/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q2b {
   public static String[][] getSequences(String[] arr) {
      String[][] nullList = new String[0][0];
      if(arr == null) return null;
      if(arr.length == 0) return nullList;
      if(arr.length == 1) return new String[][] {{arr[0]}};

      List<String> inner = new ArrayList<>();
      List<List<String>> outer = new ArrayList<>();
      for(int i = 0; i < arr.length-1; i++){
         if(Integer.parseInt(arr[i],16) <= Integer.parseInt(arr[i+1],16)){
            inner.add(arr[i]);
         } else{
            inner.add(arr[i]);
            outer.add(inner);
            inner = new ArrayList<>();
         }
      }
      inner.add(arr[arr.length-1]);
      outer.add(inner);

      String[][] result = new String[outer.size()][];
      for(int i = 0; i < outer.size(); i++){
         List<String> temp = outer.get(i);
         result[i] = temp.toArray(new String[0]);
      }

      return result;
   }
}
