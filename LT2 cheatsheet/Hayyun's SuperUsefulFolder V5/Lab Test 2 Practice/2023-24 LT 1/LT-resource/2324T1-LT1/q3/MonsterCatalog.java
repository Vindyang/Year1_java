/*
 * Name    :
 * Email ID:
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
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
      this.monsters = new ArrayList<>();

      try(Scanner sc = new Scanner(new File(pathname))){
         sc.nextLine();
         while(sc.hasNext()){
            String row = sc.nextLine();
            Scanner lineSc = new Scanner(row);
            lineSc.useDelimiter(",");

            String name = lineSc.next();
            double height = lineSc.nextDouble();
            int weight = lineSc.nextInt();

            String powerStr = lineSc.next();
            String[] power = powerStr.split("/");
            String weaknessStr = lineSc.next();
            String[] weakness = weaknessStr.split("/");

            String evolve = "";
            if(lineSc.hasNext()){
               evolve = lineSc.next();
            }

            // System.out.println(name);
            // System.out.println(height);
            // System.out.println(weight);
            // System.out.println(Arrays.asList(power));
            // System.out.println(Arrays.asList(weakness));
            // System.out.println(evolve);

            this.monsters.add(new Monster(name, height, weight, power, weakness, evolve));

         }
      } catch(FileNotFoundException e){
         throw new FileNotFoundException();
      }

      // TODO
   }

   public ArrayList<Monster> getAll() {
      return monsters;
   }   
}
