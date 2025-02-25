/*
 * Name    : Vindy Ariya Anggiono
 * Email ID: 01484332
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
   public MonsterCatalog(String pathname) throws FileNotFoundException{

      // TODO
      monsters = new ArrayList<Monster>();
      
      //use scanner class to access file
      try (Scanner filein = new Scanner(new File(pathname))){

         filein.nextLine();

         while (filein.hasNextLine()) {
            String line = filein.nextLine();

            Scanner linesc = new Scanner (line);
            linesc.useDelimiter(",");

            String name = linesc.next();
            double height = linesc.nextDouble();
            int weight = linesc.nextInt();

            String powersString = linesc.next();
            String[] powers = powersString.split("/");

            String weakString = linesc.next();
            String[] weak = weakString.split("/");

            String evolveTo = null;
            if (linesc.hasNext())
               evolveTo = linesc.next();

            monsters.add(new Monster(name, height, weight, powers, weak, evolveTo));
            linesc.close();
         }
      }
      
   }

   public ArrayList<Monster> getAll() {
      return monsters;
   }   
}
