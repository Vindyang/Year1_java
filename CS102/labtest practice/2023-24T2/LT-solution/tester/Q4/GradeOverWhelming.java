import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class GradeOverWhelming {

   private static double checkInterfaceOverwhelming() {
      System.out.println("=== Check interface Overwhelming ===");
      double totalScore = 0;
      double score;

      boolean isSpecial = Special.class.isAssignableFrom(Overwhelming.class);
      score = isSpecial ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Is Special? %s (%.2f)\n", isSpecial, score);

      boolean isDangerous = Dangerous.class.isAssignableFrom(Overwhelming.class);
      score = isDangerous ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Is Dangerous? %s (%.2f)\n", isDangerous, score);

      System.out.println();

      return totalScore;
   }

   public static void main(String[] args) {

      double totalScore = 0;


      try {
         totalScore += checkInterfaceOverwhelming();
      } catch (Throwable t) {
         t.printStackTrace();
      }

      System.out.println("Total: " + totalScore);

   }
}
