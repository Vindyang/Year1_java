
// DO NOT EDIT
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;
import java.util.Vector;

public class GradeQ3c {
   private static boolean VERBOSE = true;

   private final Collection<Team> teams;
   private double minGPA;
   private int maxAllowed;
   private final String expectedValidTeams;
   private final String expectedInvalidTeams;
   private final double marks;

   private double run() {
      double awarded = 0;
      String actualValidTeams = null;
      String actualInvalidTeams = null;
      try {
         Team[] invalidTeams = Q3c.removeInvalidTeams(teams, minGPA, maxAllowed);

         List<Team> validTeams = new ArrayList<Team>(teams);
         Collections.sort(validTeams);
         actualValidTeams = Objects.toString(validTeams);

         Arrays.sort(invalidTeams);
         actualInvalidTeams = Arrays.toString(invalidTeams);

      } catch (Throwable t) {
         actualValidTeams = t.toString();
         if (!expectedValidTeams.equals(actualValidTeams))
            t.printStackTrace();

      }

      if (expectedValidTeams.equals(actualValidTeams) && expectedInvalidTeams.equals(actualInvalidTeams))
         awarded = marks;

      if (VERBOSE) {
         System.out.printf("minGPA=%.1f  maxAllowed=%d%n", minGPA, maxAllowed);
         System.out.printf("Expected: Valid=%-24s  Invalid=%s%n", expectedValidTeams, expectedInvalidTeams);
         System.out.printf("Actual:   Valid=%-24s  Invalid=%s%n", actualValidTeams, actualInvalidTeams);
         System.out.printf("Score:    %.2f%n", awarded);
         System.out.println();
      } else {
         System.out.printf(",%.2f", awarded);

      }
      return awarded;
   }

   public GradeQ3c(Collection<Team> teams, double minGPA, int maxAllowed, String expectedValidTeams,
         String expectedInvalidTeams, double marks) {
      this.teams = teams;
      this.minGPA = minGPA;
      this.maxAllowed = maxAllowed;
      this.expectedValidTeams = expectedValidTeams;
      this.expectedInvalidTeams = expectedInvalidTeams;
      this.marks = marks;
   }

   public static void main(String[] args) {
      VERBOSE = args.length == 0;

      List<Team> teamList = List.of(
            new Team("G1", new Student[] {
                  new Student("stuA", 3.7),
                  new Student("stuB", 3.8),
                  new Student("stuC", 3.6),
                  new Student("stuD", 3.9),
                  new Student("stuAA", 4.2),
            }),
            new Team("G2", new Student[] {
                  new Student("stuE", 4.0),
                  new Student("stuF", 3.8),
                  new Student("stuG", 3.9),
                  new Student("stuH", 3.7),
                  new Student("stuAB", 4.2),
            }),
            new Team("G3", new Student[] {
                  new Student("stuI", 3.8),
                  new Student("stuI", 3.8),
                  new Student("stuK", 3.9),
                  new Student("stuL", 3.9),
                  new Student("stuAC", 4.2),
            }),
            new Team("G4", new Student[] {
                  new Student("stuM", 4.0),
                  new Student("stuN", 3.8),
                  new Student("stuO", 4.8),
                  new Student("stuP", 3.9),
                  new Student("stuQ", 3.7),
                  new Student("stuAD", 4.2),
            }),
            new Team("G5", new Student[] {
                  new Student("stuR", 3.7),
                  new Student("stuS", 3.8),
                  new Student("stuT", 3.8),
                  new Student("stuU", 3.7),
                  new Student("stuAE", 4.2),
            }),
            new Team("G6", new Student[] {
                  new Student("stuV", 3.7),
                  new Student("stuW", 3.6),
                  new Student("stuX", 3.5),
                  new Student("stuY", 3.4),
                  new Student("stuZ", 3.8),
                  new Student("stuAF", 4.2),
            }));

      if (VERBOSE) {
         System.out.println("Source for creating Collection<Team> for all tests.");
         for (var team : teamList) {
            System.out.printf("%s %s%n", team, Arrays.toString(team.getMembers()));
         }
         System.out.println();
      }

      GradeQ3c[] tests = {
            new GradeQ3c(new Vector<Team>(teamList),
                  3.8, 3, "[G1, G5, G6]", "[G2, G3, G4]", 1),
            new GradeQ3c(new LinkedList<Team>(teamList),
                  3.8, 4, "[G1, G2, G5, G6]", "[G3, G4]", 1),
            new GradeQ3c(new TreeSet<Team>(teamList),
                  3.9, 3, "[G1, G2, G3, G5, G6]", "[G4]", 1),
            new GradeQ3c(new HashSet<Team>(teamList),
                  4.0, 5, "[G1, G2, G3, G4, G5, G6]", "[]", 1),
            new GradeQ3c(new ArrayList<Team>(teamList),
                  3.3, 0, "[]", "[G1, G2, G3, G4, G5, G6]", 1),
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
