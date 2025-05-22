import java.util.ArrayList;
import java.util.List;

public class GradeUtility1 extends GradeUtility {

   @Override
   protected void setupTestData() {
      testDataArr = new TestData[] {
            new TestData("null", "[]", null),

            new TestData("No bag", "[]"),

            new TestData("Only 1 empty bag", "[]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0))
                  }),

            new TestData("Only 1 bag with items",
                  "[Bag(Jack-[Item:Milk, Item:Bread])]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0),
                              new Item[] { new Item("Milk"), new Item("Bread") })
                  }),

            new TestData("Only 2 out of 4 bags with items",
                  "[Bag(Bruce-[Item:Money]), Bag(Jack-[Item:Milk, Item:Bread])]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0),
                              new Item[] { new Item("Milk"), new Item("Bread") }),
                        new Bag(new Person("Jill", 0)),
                        new Bag(new Person("Mary", 0)),
                        new Bag(new Person("Bruce", 0),
                              new Item[] { new Item("Money") }),
                  }),
      };
   }

   @Override
   protected String getActual(TestData testData) {
      var bagList = new ArrayList<Bag>();
      if (testData.getBags() != null) {
         for (Bag b : testData.getBags()) {
            bagList.add(b);
         }
      }
      List<Bag> actual = Utility1.getNonEmptyBags(bagList);
      sortBags(actual);
      return actual.toString();
   }

   public static void main(String[] args) {
      double totalScore = 0;

      try {
         System.out.println("=== Grade Utility1.getNonEmptyBags() ===");

         totalScore += new GradeUtility1().doTests(1);
      } catch (Throwable t) {
         t.printStackTrace();
      }

      System.out.printf("Total: %.2f\n", totalScore);
   }

}
