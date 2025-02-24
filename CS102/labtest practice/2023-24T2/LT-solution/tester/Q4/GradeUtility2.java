import java.util.ArrayList;
import java.util.List;

public class GradeUtility2 extends GradeUtility {

   @Override
   protected void setupTestData() {
      testDataArr = new TestData[] {
            new TestData("null", "[]", null),

            new TestData("No bag", "[]"),

            new TestData("Only 1 empty bag", "[Bag(Jack-[])]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0))
                  }),

            new TestData("1 out of 1 bag matched",
                  "[Bag(Jack-[Item:Milk, Item:Bread])]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0),
                              new Item[] { new Item("Milk"), new Item("Bread") })
                  }),

            new TestData("0 out of 4 bags matched",
                  "[]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0),
                              new Item[] { new Artifact("Charm") }),
                        new Bag(new Person("Paul", 0),
                              new Item[] { new Sword("Blue Blade") }),
                        new Bag(new Person("Dan", 0),
                              new Item[] { new LegendarySword("Excalibur") }),
                        new Bag(new Person("Tom", 0),
                              new Item[] { new Artifact("Charm"),
                                    new LegendarySword("Excalibur") }),
                  }),

            new TestData("2 out of 5 bags matched",
                  "[Bag(Jill-[Item:Milk]), Bag(Mary-[Item:Milk])]",
                  new Bag[] {
                        new Bag(new Person("Jill", 0),
                              new Item[] { new Item("Milk") }),
                        new Bag(new Person("Mary", 0),
                              new Item[] { new Item("Milk") }),
                        new Bag(new Person("Jack", 0),
                              new Item[] { new Artifact("Charm") }),
                        new Bag(new Person("Paul", 0),
                              new Item[] { new Sword("Blue Blade") }),
                        new Bag(new Person("Tom", 0),
                              new Item[] { new Artifact("Charm"),
                                    new Sword("Red Blade") }),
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
      List<Bag> actual = Utility2.getBagsWithNoFamousNoDangerousObjects(bagList);
      sortBags(actual);
      return actual.toString();
   }

   public static void main(String[] args) {
      double totalScore = 0;

      try {
         System.out.println("=== Grade Utility2.getBagsWithNoFamousNoDangerousItems() ===");

         totalScore += new GradeUtility2().doTests(1.5);
      } catch (Throwable t) {
         t.printStackTrace();
      }

      System.out.printf("Total: %.2f\n", totalScore);
   }

}
