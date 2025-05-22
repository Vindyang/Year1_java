import java.util.Arrays;

public abstract class TestUtility {
   protected TestData[] testDataArr = null;

   protected abstract void setupTestData();

   protected abstract String getActual(TestData testData);

   protected void doTests() {
      setupTestData();
      if (testDataArr == null)
         throw new RuntimeException("No test data");

      boolean passAll = true;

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

         passAll = passAll && result;
      }

      System.out.println(passAll ? "PASS" : "FAIL");

   }
}