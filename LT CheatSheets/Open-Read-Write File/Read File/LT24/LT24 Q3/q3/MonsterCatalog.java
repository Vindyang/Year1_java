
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
   public MonsterCatalog(String pathname) throws FileNotFoundException {
      // TODO
      monsters = new ArrayList<Monster>();

      try (Scanner file = new Scanner(new File(pathname))) {
         // System.out.println(file.nextLine());

         file.nextLine();

         while (file.hasNextLine()) {
            String line = file.nextLine();

            Scanner sc = new Scanner(line);
            sc.useDelimiter(",");

            String name = sc.next();
            double height = sc.nextDouble();
            int weight = sc.nextInt();

            String powersStr = sc.next();
            String[] powers = powersStr.split("/");

            String weaknessStr = sc.next();
            String[] weakness = weaknessStr.split("/");

            String evolve = null;
            if (sc.hasNext()) {
               evolve = sc.next();
            }

            monsters.add(new Monster(name, height, weight, powers, weakness, evolve));

            sc.close();
         }
      }
   }

   public ArrayList<Monster> getAll() {
      return monsters;
   }

}
