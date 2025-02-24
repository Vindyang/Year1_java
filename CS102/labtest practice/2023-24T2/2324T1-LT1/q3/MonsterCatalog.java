/*
 * Name    :
 * Email ID:
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MonsterCatalog {
   private ArrayList<Monster> monsters;

   /**
    * This constructor will create Monster instances and add to instance variable
    * monsters by reading the monsters' details from the specified text file.
    * 
    * @param pathname Filename of text file that contains monsters' details.
    * @throws FileNotFoundException When the given filename does not exist.
    */
   public MonsterCatalog(String pathname) {

      // TODO
   }

   public ArrayList<Monster> getAll() {
      return monsters;
   }   
}
