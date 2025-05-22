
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

public class Q3cTest {
   private final Collection<Team> teams;
   private double minGPA;
   private int maxAllowed;
   private final String expectedValidTeams;
   private final String expectedInvalidTeams;

   private boolean run() {
      boolean pass = false;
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
         pass = true;

      System.out.printf("minGPA=%.1f  maxAllowed=%d%n", minGPA, maxAllowed);
      System.out.printf("Expected: Valid=%-24s  Invalid=%s%n", expectedValidTeams, expectedInvalidTeams);
      System.out.printf("Actual:   Valid=%-24s  Invalid=%s%n", actualValidTeams, actualInvalidTeams);
      System.out.printf("%s%n", pass ? "PASS" : "FAIL");
      System.out.println();

      return pass;
   }

   public Q3cTest(Collection<Team> teams, double minGPA, int maxAllowed, String expectedValidTeams,
         String expectedInvalidTeams) {
      this.teams = teams;
      this.minGPA = minGPA;
      this.maxAllowed = maxAllowed;
      this.expectedValidTeams = expectedValidTeams;
      this.expectedInvalidTeams = expectedInvalidTeams;
   }

   public static void main(String[] args) {
      List<Team> teamList = List.of(
            new Team("T1", new Student[] {
                  new Student("stuA", 3.8),
                  new Student("stuB", 3.9),
                  new Student("stuC", 3.7),
                  new Student("stuD", 4.0),
            }),
            new Team("T2", new Student[] {
                  new Student("stuE", 4.1),
                  new Student("stuF", 3.9),
                  new Student("stuG", 4.0),
                  new Student("stuH", 3.8),
            }),
            new Team("T3", new Student[] {
                  new Student("stuI", 3.9),
                  new Student("stuI", 3.9),
                  new Student("stuK", 4.0),
                  new Student("stuL", 4.0),
            }),
            new Team("T4", new Student[] {
                  new Student("stuM", 4.1),
                  new Student("stuN", 3.9),
                  new Student("stuO", 4.1),
                  new Student("stuP", 4.0),
                  new Student("stuQ", 3.8),
            }),
            new Team("T5", new Student[] {
                  new Student("stuR", 3.8),
                  new Student("stuS", 3.9),
                  new Student("stuT", 3.9),
                  new Student("stuU", 3.8),
            }),
            new Team("T6", new Student[] {
                  new Student("stuV", 3.8),
                  new Student("stuW", 3.7),
                  new Student("stuX", 3.6),
                  new Student("stuY", 3.5),
                  new Student("stuZ", 3.9),
            }));

      System.out.println("Source for creating Iterable<Team> for all tests.");
      for (var team : teamList) {
         System.out.printf("%s %s%n", team, Arrays.toString(team.getMembers()));
      }
      System.out.println();

      Q3cTest[] tests = {
            new Q3cTest(new Vector<Team>(teamList), 3.9, 2, "[T1, T5, T6]", "[T2, T3, T4]"),
            new Q3cTest(new LinkedList<Team>(teamList), 3.9, 3, "[T1, T2, T5, T6]", "[T3, T4]"),
            new Q3cTest(new TreeSet<Team>(teamList), 4.0, 2, "[T1, T2, T3, T5, T6]", "[T4]"),
            new Q3cTest(new HashSet<Team>(teamList), 4.1, 4, "[T1, T2, T3, T4, T5, T6]", "[]"),
            new Q3cTest(new ArrayList<Team>(teamList), 3.2, 1, "[]", "[T1, T2, T3, T4, T5, T6]"),
      };

      for (int i = 0; i < tests.length; i++) {
         System.out.printf("--- Test %d ---%n", i + 1);
         tests[i].run();
      }
   }
}
