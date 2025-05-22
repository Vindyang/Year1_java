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
   public MonsterCatalog(String pathname) throws FileNotFoundException {

      monsters = new ArrayList<Monster>();

      try (Scanner fileIn = new Scanner(new File(pathname))) {

         // skip header line
         fileIn.nextLine();

         // read the rows
         while (fileIn.hasNextLine()) {
            String line = fileIn.nextLine();

            Scanner lineSc = new Scanner(line);
            lineSc.useDelimiter(",");

            String name = lineSc.next();
            double height = lineSc.nextDouble();
            int weight = lineSc.nextInt();

            String powersStr = lineSc.next();
            String[] powers = powersStr.split("/");

            String weaknessStr = lineSc.next();
            String[] weakness = weaknessStr.split("/");

            String evolveTo = null;
            if (lineSc.hasNext())
               evolveTo = lineSc.next();

            monsters.add(new Monster(name, height, weight, powers, weakness, evolveTo));

            lineSc.close();
         }
      }
   }

   public ArrayList<Monster> getAll() {
      return monsters;
   }
}
