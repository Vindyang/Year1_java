
// DO NOT EDIT
import java.util.Arrays;

public class GradeQ2b {
   private static boolean VERBOSE = true;

   private final String[] data;
   private final String expected;
   private final double marks;

   private GradeQ2b(String[] data, String expected, double marks) {
      this.data = data;
      this.expected = expected;
      this.marks = marks;
   }

   private double run() {
      double awarded = 0;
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
         awarded = marks;

      if (VERBOSE) {
         System.out.printf("Input:    %s%n", Arrays.toString(data));
         System.out.println("Expected: " + expected);
         System.out.println("Actual:   " + actual);
         System.out.printf("Score:    %.2f%n", awarded);
         System.out.println();
      } else {
         System.out.printf(",%.2f", awarded);

      }
      return awarded;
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
      VERBOSE = args.length == 0;

      GradeQ2b[] tests = {
            new GradeQ2b(null, "null", 0.5),
            new GradeQ2b(new String[0], "[]", 0.5),
            new GradeQ2b(new String[] { "DA" },
                  toString(new String[][] { { "DA" } }), 1.0),
            new GradeQ2b(new String[] { "E0", "0EF", "E1B", "-EF", "E8", "EA" },
                  toString(new String[][] { { "E0", "0EF", "E1B" }, { "-EF", "E8", "EA" }, }), 1.5),
            new GradeQ2b(new String[] { "F8", "F10", "-FAF", "0fa1", "FA2", "fb", "FB", "0FF", },
                  toString(new String[][] { { "F8", "F10" }, { "-FAF", "0fa1", "FA2" }, { "fb", "FB", "0FF" }, }), 1.5),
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
