import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class TestHero {
   private static void checkHero() {
      System.out.println("=== Check Hero ===");

      Hero hero = new Hero("Wolverine", 1,
            new String[] { "Adamantium", "Regenerate" }, "James Howlett");

      boolean isPerson = hero instanceof Person;
      System.out.printf("Is a Person? %s\n", isPerson);

      boolean isSpecial = (hero instanceof Special);
      System.out.printf("Is Special? %s\n", isSpecial);

      // + getAbilitiesDesc(): String
      String mtdAbilitiesResult;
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
               mtdAbilitiesResult = "true";
            } else {
               mtdAbilitiesResult = "Output mismatch; Expected:\""
                     + expected + "\" Actual:\"" + actual + "\"";

            }
         }

      } catch (NoSuchMethodException e) {
         mtdAbilitiesResult = "No getAbilitiesDesc() method";
      }
      System.out.printf("Check '+ getAbilitiesDesc(): String' ? %s\n", mtdAbilitiesResult);

      // # getSecretIdentity(): String
      String mtdSecretIDResult;
      try {
         Method mtd = Hero.class.getDeclaredMethod("getSecretIdentity");

         if (!Modifier.isProtected(mtd.getModifiers())) {
            mtdSecretIDResult = "Modifier is wrong.";
         } else if (mtd.getParameterCount() != 0) {
            mtdSecretIDResult = "Parameter count is wrong'.";
         } else if (!String.class.equals(mtd.getReturnType())) {
            mtdSecretIDResult = "Does not return string'.";
         } else {
            mtdSecretIDResult = "true";
         }

      } catch (NoSuchMethodException e) {
         mtdSecretIDResult = "No getSecretIdentity() method";
      }
      System.out.printf("Check '# getSecretIdentity(): String' ? %s\n", mtdSecretIDResult);

      System.out.println();

   }

   private static void checkInterfaceOverwhelming() {
      System.out.println("=== Check interface Overwhelming ===");

      boolean isSpecial = Special.class.isAssignableFrom(Overwhelming.class);
      System.out.printf("Is Special? %s\n", isSpecial);

      boolean isDangerous = Dangerous.class.isAssignableFrom(Overwhelming.class);
      System.out.printf("Is Dangerous? %s\n", isDangerous);

      System.out.println();
   }

   private static void checkSuperHero() {
      System.out.println("=== Check SuperHero ===");

      final String secretID = "Charles Xavier";
      SuperHero shero = new SuperHero("Prof. X", 1,
            new String[] { "Telepath", "Mind control" }, secretID);

      boolean isHero = shero instanceof Hero;
      System.out.printf("Is a Hero? %s\n", isHero);

      boolean isFamous = (shero instanceof Famous);
      System.out.printf("Is Famous? %s\n", isFamous);

      boolean isOverwhelming = (shero instanceof Overwhelming);
      System.out.printf("Is Overwhelming? %s\n", isOverwhelming);

      // + getSecretIdentity(): String
      String mtdResult;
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
               mtdResult = "true";

            } else {
               mtdResult = "Does not return secret identity";
            }
         }

      } catch (NoSuchMethodException e) {
         mtdResult = "No getSecretIdentity() method";
      }
      System.out.printf("Check '# getSecretIdentity(): String' ? %s\n", mtdResult);

      System.out.println();
   }

   public static void main(String[] args) {
      System.out.println("=== Hint: Arrays.toString(arr)===");
      String[] arr = { "cat", "dog" };
      System.out.println(Arrays.toString(arr));
      System.out.println();

      try {
         checkHero();
      } catch (Throwable t) {
         t.printStackTrace();
      }

      try {
         checkInterfaceOverwhelming();
      } catch (Throwable t) {
         t.printStackTrace();
      }

      try {
         checkSuperHero();
      } catch (Throwable t) {
         t.printStackTrace();
      }

   }
}
