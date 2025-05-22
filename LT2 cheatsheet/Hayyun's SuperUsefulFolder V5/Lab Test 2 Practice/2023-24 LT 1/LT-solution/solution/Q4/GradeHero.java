import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class GradeHero {
   private static double checkHero() {
      System.out.println("=== Check Hero ===");
      double totalScore = 0;
      double score;

      Hero hero = new Hero("Wolverine", 1,
            new String[] { "Adamantium", "Regenerate" }, "James Howlett");

      boolean isPerson = hero instanceof Person;
      score = isPerson ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Is a Person? %s (%.2f)\n", isPerson, score);

      boolean isSpecial = (hero instanceof Special);
      score = isSpecial ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Is Special? %s (%.2f)\n", isSpecial, score);

      // + getAbilitiesDesc(): String
      String mtdAbilitiesResult;
      boolean hasMtdGetAbilitiesDesc = false;
      try {
         Method mtd = Hero.class.getDeclaredMethod("getAbilitiesDesc");

         if (!Modifier.isPublic(mtd.getModifiers())) {
            mtdAbilitiesResult = "Modifier is wrong.";
         } else if (mtd.getParameterCount() != 0) {
            mtdAbilitiesResult = "Parameter count is wrong'.";
         } else if (!String.class.equals(mtd.getReturnType())) {
            mtdAbilitiesResult = "Does not return string'.";
         } else {
            final String expected = "[Adamantium, Regenerate]";
            String actual = hero.getAbilitiesDesc();

            if (expected.equals(actual)) {
               hasMtdGetAbilitiesDesc = true;
               mtdAbilitiesResult = "true";
            } else {
               mtdAbilitiesResult = "Output mismatch; Expected:\""
                     + expected + "\" Actual:\"" + actual + "\"";

            }
         }

      } catch (NoSuchMethodException e) {
         mtdAbilitiesResult = "No getAbilitiesDesc() method";
      }
      score = hasMtdGetAbilitiesDesc ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Check '+ getAbilitiesDesc(): String' ? %s (%.2f)\n", mtdAbilitiesResult, score);

      // # getSecretIdentity(): String
      String mtdSecretIDResult;
      boolean hasMtdGetSecretIdentity = false;
      try {
         Method mtd = Hero.class.getDeclaredMethod("getSecretIdentity");

         if (!Modifier.isProtected(mtd.getModifiers())) {
            mtdSecretIDResult = "Modifier is wrong.";
         } else if (mtd.getParameterCount() != 0) {
            mtdSecretIDResult = "Parameter count is wrong'.";
         } else if (!String.class.equals(mtd.getReturnType())) {
            mtdSecretIDResult = "Does not return string'.";
         } else {
            hasMtdGetSecretIdentity = true;
            mtdSecretIDResult = "true";
         }

      } catch (NoSuchMethodException e) {
         mtdSecretIDResult = "No getSecretIdentity() method";
      }
      score = hasMtdGetSecretIdentity ? 0.5 : 0;
      totalScore += score;
      System.out.printf("Check '# getSecretIdentity(): String' ? %s (%.2f)\n", mtdSecretIDResult, score);

      System.out.println();

      return totalScore;
   }

   public static void main(String[] args) {
      System.out.println("=== Hint: Arrays.toString(arr)===");
      String[] arr = { "cat", "dog" };
      System.out.println(Arrays.toString(arr));
      System.out.println();

      double totalScore = 0;

      try {
         totalScore += checkHero();
      } catch (Throwable t) {
         t.printStackTrace();
      }


      System.out.println("Total: " + totalScore);

   }
}
