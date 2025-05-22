import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class GradeSuperHero {

   private static double checkSuperHero() {
      System.out.println("=== Check SuperHero ===");
      double totalScore = 0;
      double score;

      final String secretID = "Charles Xavier";
      SuperHero shero = new SuperHero("Prof. X", 1,
            new String[] { "Telepath", "Mind control" }, secretID);

      boolean isHero = shero instanceof Hero;
      score = isHero ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Is a Hero? %s (%.2f)\n", isHero, score);

      boolean isFamous = (shero instanceof Famous);
      score = isFamous ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Is Famous? %s (%.2f)\n", isFamous, score);

      boolean isOverwhelming = (shero instanceof Overwhelming);
      score = isOverwhelming ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Is Overwhelming? %s (%.2f)\n", isOverwhelming, score);

      // + getSecretIdentity(): String
      String mtdResult;
      boolean hasMtdGetSecretIdentity = false;
      try {
         Method mtd = SuperHero.class.getDeclaredMethod("getSecretIdentity");

         if (!Modifier.isPublic(mtd.getModifiers())) {
            mtdResult = "Modifier is wrong.";
         } else if (mtd.getParameterCount() != 0) {
            mtdResult = "Parameter count is wrong'.";
         } else if (!String.class.equals(mtd.getReturnType())) {
            mtdResult = "Does not return string'.";
         } else {
            String output = shero.getSecretIdentity();
            System.out.printf("Invoke getSecretIdentity(): %s %n", output);

            if (output.equals(secretID)) {
               hasMtdGetSecretIdentity = true;
               mtdResult = "true";

            } else {
               mtdResult = "Does not return secret identity";
            }
         }

      } catch (NoSuchMethodException e) {
         mtdResult = "No getSecretIdentity() method";
      }
      score = hasMtdGetSecretIdentity ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Check '# getSecretIdentity(): String' ? %s (%.2f)\n", mtdResult, score);

      System.out.println();

      return totalScore;
   }

   public static void main(String[] args) {

      double totalScore = 0;

      try {
         totalScore += checkSuperHero();
      } catch (Throwable t) {
         t.printStackTrace();
      }

      System.out.println("Total: " + totalScore);

   }
}
