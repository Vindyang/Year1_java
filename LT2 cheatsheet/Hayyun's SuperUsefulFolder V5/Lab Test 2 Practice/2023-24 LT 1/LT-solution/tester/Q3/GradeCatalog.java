import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;


class CatalogUnitGrader {
   private String filename;
   private String[] expectedAnswers;
   private double score;

   public CatalogUnitGrader(String filename, String[] expectedAnswers, double score) {
      this.filename = filename;
      this.expectedAnswers = expectedAnswers;
      this.score = score;
   }

   public String getFilename() {
      return filename;
   }

   public String[] getExpectedAnswers() {
      return expectedAnswers;
   }

   public double getScore() {
      return score;
   }

   public double checkAnswer(ArrayList<Monster> monsters) {
      if (monsters == null || monsters.size() != expectedAnswers.length)
         return 0;

      for (int i = 0; i < expectedAnswers.length; i++) {
         String ans = expectedAnswers[i];
         String monStr = monsters.get(i).toString();
         if (!ans.equals(monStr)) {
            System.out.println("-- Mismatch entry " + i + " --");
            System.out.println("Expected: '" + ans + "' len=" + ans.length());
            System.out.println("Actual  : '" + monStr + "' len=" + monStr.length());
            System.out.println();

            return 0;
         }
      }
      return score;
   }

   public double checkAnswer(FileNotFoundException e) {
      if (expectedAnswers == null)
         return score;
      return 0;
   }
}

public class GradeCatalog {

   private static final boolean VERBOSE = true;

   public static void main(String[] args) {

      CatalogUnitGrader[] graders = {
            new CatalogUnitGrader("404.txt",
                  null, 1),
            new CatalogUnitGrader("monsters1-grading.txt",
                  new String[] {
                        "GPeekAhChoo [ 21.33ft, 313lbs, powers={ElectricG}, weakness={GroundG} ]",
                        "GSimplersaur [ 2.92ft, 14lbs, powers={GrassG}, weakness={FireG} ]"
                  }, 2),
            new CatalogUnitGrader("monsters2-grading.txt",
                  new String[] {
                        "GPeekAhChoo [ 21.33ft, 313lbs, powers={ElectricG}, weakness={GroundG} ]",
                        "GSenorita [ 22.92ft, 314lbs, powers={GrassG}, weakness={FireG,IceG,PoisonG} ]",
                        "GUnix [ 228.83ft, 3463lbs, powers={RockG,GroundG}, weakness={WaterG,GrassG} ]"
                  }, 1),
            new CatalogUnitGrader("monsters3-grading.txt",
                  new String[] {
                        "GSquirTort [ 31.66ft, 149lbs, powers={WaterG}, weakness={GrassG,ElectricG}, evolveTo=GSprayTort ]",
                        "GCharaider [ 32.0ft, 418lbs, powers={FireG}, weakness={WaterG,GroundG,RockG}, evolveTo=GCharVadar ]",
                        "GCharVadar [ 33.58ft, 441lbs, powers={FireG}, weakness={WaterG,GroundG,RockG}, evolveTo=GCharDragon ]",
                        "GCharDragon [ 35.58ft, 4199lbs, powers={FireG,FlyingG}, weakness={WaterG,GroundG,RockG} ]",
                        "GSprayTort [ 33.25ft, 449lbs, powers={WaterG}, weakness={GrassG,ElectricG}, evolveTo=GBlastTort ]",
                        "GBabasaurus [ 32.33ft, 415lbs, powers={GrassG,PoisonG}, weakness={FireG,IceG,FlyingG}, evolveTo=GIvysaurus ]",
                        "GIvysaurus [ 33.25ft, 428lbs, powers={GrassG,PoisonG}, weakness={FireG,IceG,FlyingG}, evolveTo=GVenusaurs ]",
                        "GVenusaurs [ 36.58ft, 4220lbs, powers={GrassG,PoisonG}, weakness={FireG,IceG,FlyingG} ]",
                        "GBlastTort [ 35.25ft, 4188lbs, powers={WaterG}, weakness={GrassG,ElectricG} ]"
                  }, 1),
      };

      double awarded = 0;
      double total = 0;

      for (int i = 0; i < graders.length; i++) {
         CatalogUnitGrader grader = graders[i];
         String filename = grader.getFilename();
         System.out.println("=== Test " + (i + 1) + ": " + filename + " ===");

         double testScore = 0;
         try {
            MonsterCatalog catalog = new MonsterCatalog(filename);
            ArrayList<Monster> monsters = catalog.getAll();

            if (VERBOSE) {
               for (var mon : monsters) {
                  System.out.println(mon);
               }

               System.out.println("Expected answers: " + Arrays.toString(grader.getExpectedAnswers()));
            }

            testScore = grader.checkAnswer(monsters);

         } catch (FileNotFoundException e) {
            if (VERBOSE) {
               System.out.println(e);
            }
            testScore = grader.checkAnswer(e);

         } catch (Throwable throwable) {
            throwable.printStackTrace();
         }

         System.out.println("Test " + (i + 1) + ": " + testScore + "/" + grader.getScore());

         awarded += testScore;
         total += grader.getScore();

         System.out.println();

      }

      System.out.println("Total: " + awarded + "/" + total);

   }
}

