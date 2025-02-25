
/*
 * Name:
 * Email ID:
 */
import java.util.ArrayList;
import java.util.List;

public class Q2c {
   public static List<Perishable> getExpiringPerishables(List<Product> products, int numDays) {
      List<Perishable> result = new ArrayList<>();
      SimpleDate today = new SimpleDate();
      SimpleDate todayPlusNumDays = today.plusDays(numDays);
      for (Product p : products) {
         if (p instanceof Perishable perishable) {
            SimpleDate expiryDate = perishable.getExpiryDate();

            if (expiryDate.isAfter(today)
                  && (expiryDate.isBefore(todayPlusNumDays) || expiryDate.equals(todayPlusNumDays))) {
               result.add(perishable);
            }
         }
      }
      return result;
   }

   public static void main(String[] args) {
      int tcNum = 1;
      SimpleDate today = new SimpleDate();
      System.out.println(today);
      { // test case 1
         SimpleDate plus30 = today.plusDays(30);
         List<Product> products = List.of(
               new Product("P1", 140),
               new Product("P2", 780),
               new Product("P3", 470),
               new Product("P4", 250),
               new Perishable("P5", 760, plus30),
               new Product("P6", 250),
               new Product("P7", 250),
               new Perishable("P8", 760, today.plusDays(31)));
         List<Perishable> result = getExpiringPerishables(products, 30);
         System.out.printf("Test Case %d%n", tcNum++);
         System.out.printf("Expected:[(P5, " + plus30 + ")]%n");
         System.out.printf("Actual  :%s%n", result);
         System.out.println();
      }
      { // test case 2
         List<Product> products = List.of(
               new Product("P1", 140),
               new Product("P2", 780),
               new Product("P3", 470),
               new Product("P4", 250),
               new Product("P5", 760),
               new Product("P6", 250),
               new Product("P7", 250),
               new Product("P8", 760));
         List<Perishable> result = getExpiringPerishables(products, 30);
         System.out.printf("Test Case %d%n", tcNum++);
         System.out.printf("Expected:[]%n");
         System.out.printf("Actual  :%s%n", result);
         System.out.println();
      }
      { // test case 3
         SimpleDate plus30 = today.plusDays(30);
         SimpleDate plus29 = today.plusDays(29);
         List<Product> products = List.of(
               new Product("P1", 140),
               new Product("P2", 780),
               new Product("P3", 470),
               new Product("P4", 250),
               new Product("P5", 760),
               new Product("P6", 250),
               new Perishable("P7", 760, plus30),
               new Perishable("P8", 760, plus29),
               new Product("P9", 760));
         List<Perishable> result = getExpiringPerishables(products, 30);
         System.out.printf("Test Case %d%n", tcNum++);
         System.out.printf("Expected:[(P7, " + plus30 + "), (P8, " + plus29 + ")]%n");
         System.out.printf("Actual  :%s%n", result);
         System.out.println();
      }
   }

}
