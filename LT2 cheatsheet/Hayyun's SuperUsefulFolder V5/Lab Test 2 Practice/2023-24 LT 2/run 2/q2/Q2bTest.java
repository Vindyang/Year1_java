
// DO NOT EDIT
import java.util.Arrays;

public class Q2bTest {
   private final String[] data;
   private final String expected;

   private Q2bTest(String[] data, String expected) {
      this.data = data;
      this.expected = expected;
   }

   private boolean run() {
      boolean pass = false;
      String actual = null;
      try {
         String[][] result = Q2b.getSequences(data);
         actual = toString(result);

      } catch (Throwable t) {
         actual = t.toString();
         if (!expected.equals(actual))
            t.printStackTrace();

      }

      if (expected.equals(actual))
         pass = true;

      System.out.printf("Input:    %s%n", Arrays.toString(data));
      System.out.println("Expected: " + expected);
      System.out.println("Actual:   " + actual);
      System.out.printf("%s%n", pass ? "PASS" : "FAIL");
      System.out.println();

      return pass;
   }

   private static String toString(String[][] arr) {
      if (arr == null)
         return "null";

      String[] sArr = new String[arr.length];
      for (int i = 0; i < arr.length; i++) {
         sArr[i] = Arrays.toString(arr[i]);
      }

      return Arrays.toString(sArr);
   }

   public static void main(String[] args) {
      Q2bTest[] tests = {
            new Q2bTest(null, "null"),
            new Q2bTest(new String[0], "[]"),
            new Q2bTest(new String[] { "A" },
                  toString(new String[][] { { "A" } })),
            new Q2bTest(new String[] { "0", "0F", "1B", "-F", "8", "A" },
                  toString(new String[][] { { "0", "0F", "1B" }, { "-F", "8", "A" }, })),
            new Q2bTest(new String[] { "8", "10", "-AF", "0a1", "A2", "b", "B", "0F", },
                  toString(new String[][] { { "8", "10" }, { "-AF", "0a1", "A2" }, { "b", "B", "0F" }, })),
      };

      for (int i = 0; i < tests.length; i++) {
         System.out.printf("--- Test %d ---%n", i + 1);
         tests[i].run();
      }
   }
}
