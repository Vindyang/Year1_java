import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class PersonCmptr implements Comparator<Person> {

   @Override
   public int compare(Person p1, Person p2) {
      int nameDiff = p1.getName().compareTo(p2.getName());
      if (nameDiff != 0)
         return nameDiff;

      return p1.getRegionID() - p2.getRegionID();
   }

}

class BagCmptr implements Comparator<Bag> {

   @Override
   public int compare(Bag o1, Bag o2) {
      Person p1 = o1.getOwner();
      Person p2 = o2.getOwner();

      return new PersonCmptr().compare(p1, p2);

   }
}

public abstract class GradeUtility {
   protected TestData[] testDataArr = null;

   protected abstract void setupTestData();

   protected abstract String getActual(TestData testData);

   protected void sortBags(List<Bag> bags) {
      Collections.sort(bags, new BagCmptr());
   }

   protected void sortPersons(List<Person> persons) {
      Collections.sort(persons, new PersonCmptr());
   }

   protected double doTests(double score) {
      setupTestData();
      if (testDataArr == null)
         throw new RuntimeException("No test data");

      int passCount = 0;

      for (int i = 0; i < testDataArr.length; i++) {
         var testData = testDataArr[i];

         System.out.printf("%d: %s\n", i + 1, testData.getTitle());
         Bag[] bags = testData.getBags();
         System.out.printf("Data: %s\n", Arrays.toString(bags));
         System.out.println();

         var actual = getActual(testData);

         var expected = testData.getExpected();
         boolean result = expected.equals(actual.toString());
         System.out.println("Expected: " + expected);
         System.out.println("Actual: " + actual);
         System.out.println("Result: " + result);
         System.out.println();

         if (result)
            passCount++;
      }

      double awarded = 0;

      // all pass
      if (passCount == testDataArr.length)
         awarded = score;

      return awarded;

   }
}