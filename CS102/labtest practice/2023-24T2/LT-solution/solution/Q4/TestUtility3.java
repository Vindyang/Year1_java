import java.util.Arrays;
import java.util.List;

public class TestUtility3 extends TestUtility {

   @Override
   protected void setupTestData() {
      testDataArr = new TestData[] {
            new TestData("null", "[]", null),

            new TestData("No bag", "[]"),

            new TestData("Only 1 empty bag", "[]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0))
                  }),

            new TestData("1 out of 1 valid bag matched",
                  "[Bag(Jack-[Sword:Green Blade, LegendarySword:Excalibur, DarkArtifact:Skull])]",
                  new Bag[] {
                        new Bag(new Person("Jack", 0),
                              new Item[] {
                                    new Sword("Green Blade"),
                                    new LegendarySword("Excalibur"),
                                    new DarkArtifact("Skull")
                              }),
                  }),

            new TestData("3 out of 7 valid bag matched",
                  "[Bag(Jack-[Sword:Green Blade]), Bag(Paul-[LegendarySword:Excalibur]), Bag(Tom-[DarkArtifact:Skull])]",
                  new Bag[] {
                        new Bag(new Person("May", 0),
                              new Item[] { new Artifact("Charm") }),
                        new Bag(new Person("Jack", 0),
                              new Item[] { new Sword("Green Blade"), }),
                        new Bag(new Person("Paul", 0),
                              new Item[] { new LegendarySword("Excalibur"), }),
                        new Bag(new Person("Mary", 0),
                              new Item[] {
                                    new Item("Milk"),
                                    new DarkArtifact("Blood Crystal"),
                              }),
                        new Bag(new Person("Cindy", 0),
                              new Item[] {
                                    new Item("Milk"),
                                    new LegendarySword("Excalibur"),
                              }),
                        new Bag(new Person("Helen", 0),
                              new Item[] {
                                    new Artifact("Milk"),
                                    new Sword("Excalibur"),
                              }),

                        new Bag(new Person("Tom", 0),
                              new Item[] { new DarkArtifact("Skull") }),
                  }),

      };
   }

   @Override
   protected String getActual(TestData testData) {
      List<Bag> bagList = null;
      if (testData.getBags() != null) {
         bagList = Arrays.asList(testData.getBags());
      }
      return Utility3.getBagsWithOnlySwordsOrDarkArtifacts(bagList).toString();
   }

   public static void main(String[] args) {

      try {
         System.out.println("=== Test Utility3.getBagsWithOnlySwordsOrDarkArtifacts() ===");

         new TestUtility3().doTests();
      } catch (Throwable t) {
         t.printStackTrace();
      }

   }
}
