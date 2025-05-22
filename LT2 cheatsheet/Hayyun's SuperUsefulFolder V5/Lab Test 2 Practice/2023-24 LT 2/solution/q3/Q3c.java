/*
 * Name    :
 * Email ID:
 */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Q3c {

    public static Team[] removeInvalidTeams(Iterable<Team> teams, double minGPA, int maxAllowed) {
      List<Team> invalidTeams = new ArrayList<>();
      Iterator<Team> iter = teams.iterator();

      while (iter.hasNext()) {
         Team team = iter.next();
         if (isInvalid(team, minGPA, maxAllowed)) {
            invalidTeams.add(team);
            iter.remove();
         }
      }

      return invalidTeams.toArray(new Team[invalidTeams.size()]);
   }

   private static boolean isInvalid(Team team, double minGPA, int maxAllowed) {
      int count = 0;
      for (var student : team.getMembers()) {
         if (student.getGPA() >= minGPA)
            count++;
      }

      return count > maxAllowed;
   }
}
