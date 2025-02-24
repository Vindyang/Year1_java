
// DO NOT EDIT
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Q2aTest {
   private final String data;
   private final String expected;

   private boolean run() {
      boolean pass = false;
      String actual = null;
      try {
         var map = Q2a.getCharFreq(data);
         if (map == null)
            actual = "null";
         else {
            var sortedMap = new TreeMap<Integer, Set<Character>>();
            for (var key : map.keySet()) {
               sortedMap.put(key, new TreeSet<Character>(map.get(key)));
            }
            actual = Objects.toString(sortedMap);
         }

      } catch (Throwable t) {
         actual = t.toString();
         if (!expected.equals(actual))
            t.printStackTrace();

      }

      if (expected.equals(actual))
         pass = true;

      System.out.printf("Input:    %s%n", "".equals(data) ? "\"\"" : data);
      System.out.println("Expected: " + expected);
      System.out.println("Actual:   " + actual);
      System.out.printf("%s%n", pass ? "PASS" : "FAIL");
      System.out.println();

      return pass;
   }

   private Q2aTest(String data, String expected) {
      if (expected == null || expected.isEmpty())
         throw new IllegalArgumentException("Invalid test data.");

      this.data = data;
      this.expected = expected;
   }

   public static void main(String[] args) {
      Q2aTest[] tests = {
            new Q2aTest(null, "java.lang.IllegalArgumentException: String cannot be null"),
            new Q2aTest("", "{}"),
            new Q2aTest("a", "{1=[a]}"),
            new Q2aTest("abbbaab", "{3=[a], 4=[b]}"),
            new Q2aTest("xabxabxabbA", "{1=[A], 3=[a, x], 4=[b]}"),
      };

      for (int i = 0; i < tests.length; i++) {
         System.out.printf("--- Test %d ---%n", i + 1);
         tests[i].run();
      }
   }
}
