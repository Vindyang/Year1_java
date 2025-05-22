import java.util.ArrayList;

public class TestUtility1 extends TestUtility {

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
                  "[Bag(Jack-[Item:Milk, Item:Bread]), Bag(Bruce-[Item:Money])]",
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
      return Utility1.getNonEmptyBags(bagList).toString();
   }

   public static void main(String[] args) {

      try {
         System.out.println("=== Test Utility1.getNonEmptyBags() ===");
         new TestUtility1().doTests();
      } catch (Throwable t) {
         t.printStackTrace();
      }

   }

}
