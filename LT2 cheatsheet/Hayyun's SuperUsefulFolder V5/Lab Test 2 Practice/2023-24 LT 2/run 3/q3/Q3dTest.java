// Do NOT edit

import java.util.*;

public class Q3dTest {
   private final String expected;
   private Set<Team> teams;
   private double percent;

   public Q3dTest(Set<Team> teams, double percent, String expected) {
      this.teams = teams;
      this.percent = percent;
      this.expected = expected;
   }

   private boolean run() {
      boolean pass = false;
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
         pass = true;

      System.out.printf("Input: percent=%.2f  teams=%s%n", percent, teams);
      System.out.println("Expected: " + expected);
      System.out.println("Actual:   " + actual);
      System.out.printf("%s%n", pass ? "PASS" : "FAIL");
      System.out.println();

      return pass;
   }

   public static void main(String[] args) {

      Student stuA = new Student("A", 4.0);
      Student stuB = new Student("B", 4.0);
      Student stuC = new Student("C", 4.0);
      Student stuD = new Student("D", 4.0);
      Student stuE = new Student("E", 4.0);

      Team teamX = new Team("Tx", new Student[] {           stuD,  stuE });
      Set<Team> teams = new TreeSet<Team>(List.of(
            new Team("T1", new Student[] { stuA, stuB, stuC,       stuE }),
            new Team("T2", new Student[] { stuA, stuB, stuC,       stuE }),
            new Team("T3", new Student[] { stuA, stuB, stuC }),
            new Team("T4", new Student[] { stuA, stuB,       stuD }),
            new Team("T5", new Student[] {             stuC, stuD, stuE }),
            new Team("T6", new Student[] { stuD, stuE }),
            teamX));
      System.out.println("--- Teams used for tests below ---");
      for (var team : teams) {
         System.out.printf("%s %s%n", team.getName(), Arrays.toString(team.getMembers()));
      }
      System.out.println();

      Q3dTest[] tests = {
            new Q3dTest(null, 0.75, "java.lang.IllegalArgumentException: No team"),
            new Q3dTest(teams, 0.49, "java.lang.IllegalArgumentException: At least 50%"),
            new Q3dTest(Set.of(teamX), 1.0, "{D=[E], E=[D]}"),
            new Q3dTest(teams, 0.5, "{A=[B, C], B=[A, C], C=[A, B, E], D=[E], E=[C, D]}"),
            new Q3dTest(teams, 0.75, "{A=[B, C], B=[A, C], C=[A, B]}"),
            new Q3dTest(teams, 1.0, "{A=[B], B=[A]}"),

      };

      for (int i = 0; i < tests.length; i++) {
         System.out.printf("--- Test %d ---%n", i + 1);
         tests[i].run();
      }

   }

}