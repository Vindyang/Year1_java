import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GradeUtility4 extends GradeUtility {

   @Override
   protected void setupTestData() {

      Person jack = new Person("Jack", 0);
      Person jackToo = new Person("Jack", 2);
      Person tom = new Person("Tom", 1);
      Person jill = new Person("Jill", 0);

      testDataArr = new TestData[] {
            new TestData("null", "[]", null),

            new TestData("No bag", "[]"),

            new TestData("Only 1 empty bag", "[]",
                  new Bag[] {
                        new Bag(jack)
                  }),
            new TestData("2 out of 3 bags matched - 1 unique owner",
                  "[Jack(regionID=0)]",
                  new Bag[] {
                        new Bag(jack, new Item[] {
                              new Item("Milk"),
                              new Sword("blade")
                        }),
                        new Bag(jill, new Item[] { new Item("Milk"), }),
                        new Bag(new Person("Jack", 0),
                              new Item[] {
                                    new Item("Bread"),
                                    new DarkArtifact("Crystal Skull"),
                                    new Item("Milk"),
                              }),
                  }),
            new TestData("4 out of 7 bags matched - 3 unique owners",
                  "[Jack(regionID=0), Jack(regionID=2), Tom(regionID=1)]",
                  new Bag[] {
                        new Bag(jackToo, new Item[] { new Item("Water"), }),
                        new Bag(jack, new Item[] {
                              new Item("Milk"),
                              new Sword("blade")
                        }),
                        new Bag(jackToo, new Item[] {
                              new Item("Cola"),
                              new Sword("dagger")
                        }),
                        new Bag(jill, new Item[] { new Item("Milk"), }),
                        new Bag(jill, new Item[] {
                              new Item("Pen"),
                              new Artifact("Charm"),
                        }),
                        new Bag(new Person("Jack", 0),
                              new Item[] {
                                    new Item("Bread"),
                                    new DarkArtifact("Crystal Skull"),
                                    new Item("Milk"),
                              }),
                        new Bag(tom, new Item[] {
                              new DarkArtifact("Virus"),
                              new LegendarySword("Excalibur")
                        }),
                  }),
      };
   }

   @Override
   protected String getActual(TestData testData) {
      List<Bag> bagList = null;
      if (testData.getBags() != null) {
         bagList = Arrays.asList(testData.getBags());
      }

      List<Person> persons = Utility4.getUniqueOwnersWithDangerousObjects(bagList);
      sortPersons(persons);
      return persons.toString();
   }

   public static void main(String[] args) {
      double totalScore = 0;

      try {
         System.out.println("=== Test Utility4.getUniqueOwnersWithDangerousObjects() ===");
         totalScore += new GradeUtility4().doTests(1);
      } catch (Throwable t) {
         t.printStackTrace();
      }

      System.out.printf("Total: %.2f\n", totalScore);
   }

}
