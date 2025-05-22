// Do NOT edit
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class GradeQ3d {
   private static boolean VERBOSE = true;

   private Set<Team> teams;
   private double percent;
   private final String expected;
   private final double marks;

   public GradeQ3d(Set<Team> teams, double percent, String expected, double marks) {
      this.teams = teams;
      this.percent = percent;
      this.expected = expected;
      this.marks = marks;
   }

   private double run() {
      double awarded = 0;
      String actual = null;
      try {
         Map<String, Set<String>> result = Q3d.getFriends(teams, percent);
         actual = Objects.toString(result);

      } catch (Throwable t) {
         actual = t.toString();
         if (!expected.equals(actual))
            t.printStackTrace();

      }

      if (expected.equals(actual))
         awarded = marks;

      if (VERBOSE) {
         System.out.printf("Input: percent=%.2f  teams=%s%n", percent, teams);
         System.out.println("Expected: " + expected);
         System.out.println("Actual:   " + actual);
         System.out.printf("Score:    %.2f%n", awarded);
         System.out.println();
      } else {
         System.out.printf(",%.2f", awarded);
      }
      return awarded;
   }

   public static void main(String[] args) {
      VERBOSE = args.length == 0;

      Student stuA = new Student("a", 4.0);
      Student stuB = new Student("b", 4.0);
      Student stuC = new Student("c", 4.0);
      Student stuD = new Student("d", 4.0);
      Student stuE = new Student("e", 4.0);

      Team teamX = new Team("gX", new Student[] { stuD, stuE });
      Set<Team> teams = new TreeSet<Team>(List.of(
            new Team("g1", new Student[] { stuA, stuB, stuC, stuE }),
            new Team("g2", new Student[] { stuA, stuB, stuC, stuE }),
            new Team("g3", new Student[] { stuA, stuB, stuC }),
            new Team("g4", new Student[] { stuA, stuB, stuD }),
            new Team("g5", new Student[] { stuC, stuD, stuE }),
            new Team("g6", new Student[] { stuC, stuD, stuE }),
            teamX));

      if (VERBOSE) {
         System.out.println("--- Teams used for tests below ---");
         for (var team : teams) {
            System.out.printf("%s %s%n", team.getName(), Arrays.toString(team.getMembers()));
         }
         System.out.println();
      }

      GradeQ3d[] tests = {
            new GradeQ3d(null, 0.75, "java.lang.IllegalArgumentException: No team", 0.5),
            new GradeQ3d(teams, 0.49, "java.lang.IllegalArgumentException: At least 50%", 0.5),
            new GradeQ3d(Set.of(teamX), 1.0, "{d=[e], e=[d]}", 0.5),
            // new GradeQ3d(teams, 0.5, "{a=[b, c], b=[a, c], c=[a, b, e], d=[e], e=[c, d]}", 1),
            new GradeQ3d(teams, 0.6, "{a=[b, c], b=[a, c], c=[a, b, e], d=[e], e=[c, d]}", 0.5),
            new GradeQ3d(teams, 0.8, "{a=[b], b=[a], c=[e], e=[c]}", 0.5),
            new GradeQ3d(teams, 1.0, "{a=[b], b=[a]}", 0.5),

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