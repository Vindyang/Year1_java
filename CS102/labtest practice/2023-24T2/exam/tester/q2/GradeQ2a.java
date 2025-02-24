
// DO NOT EDIT
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class GradeQ2a {
   private static boolean VERBOSE = true;

   private final String data;
   private final String expected;
   private final double marks;

   private double run() {
      double awarded = 0;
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
         awarded = marks;

      if (VERBOSE) {
         System.out.printf("Input:    %s%n", "".equals(data) ? "\"\"" : data);
         System.out.println("Expected: " + expected);
         System.out.println("Actual:   " + actual);
         System.out.printf("Score:    %.2f%n", awarded);
         System.out.println();
      } else {
         System.out.printf(",%.2f", awarded);
      }
      return awarded;
   }

   private GradeQ2a(String data, String expected, double marks) {
      if (expected == null || expected.isEmpty() || marks <= 0)
         throw new IllegalArgumentException("Invalid test data.");

      this.data = data;
      this.expected = expected;
      this.marks = marks;
   }

   public static void main(String[] args) {
      VERBOSE = args.length == 0;

      GradeQ2a[] tests = {
            new GradeQ2a(null, "java.lang.IllegalArgumentException: String cannot be null", 1.0),
            new GradeQ2a("", "{}", 1.0),
            new GradeQ2a("z", "{1=[z]}", 1.0),
            new GradeQ2a("zgzggzg", "{3=[z], 4=[g]}", 1.0),
            new GradeQ2a("szSgGzzSsgggsZZZZS", "{1=[G], 3=[S, s, z], 4=[Z, g]}", 1.0),
      };

      double total = 0.0;
      for (int i = 0; i < tests.length; i++) {
         if (VERBOSE) {
            System.out.printf("--- Test %d ---%n", i + 1);
         }
         total += tests[i].run();
      }
      if (VERBOSE)
         System.out.printf("Total: %.2f%n", total);
      else
         System.out.printf(",%.2f%n", total);
   }
}
