// DO NOT EDIT

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class MonsterCatalogTest {
   public static void main(String[] args) {

      String[] filenameList = { "notfound.txt", "monsters1.txt", "monsters2.txt", "monsters3.txt" };

      for (int i = 0; i < filenameList.length; i++) {
         String filename = filenameList[i];
         System.out.println("=== " + (i + 1) + ": Loading " + filename + " ===");
         try {
            MonsterCatalog catalog = new MonsterCatalog(filename);
            ArrayList<Monster> monsters = catalog.getAll();

            for (var mon : monsters) {
               System.out.println(mon);
            }

         } catch (FileNotFoundException e) {
            System.out.println(filename + " is not found.");
         }

         System.out.println();

      }

   }
}
