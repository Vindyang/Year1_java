/*
 * Name    :
 * Email ID:
 */

import java.util.*;

public class Q3c {

    public static Team[] removeInvalidTeams(Iterable<Team> submissions, double minGPA, int maxAllowed) {
        List<Team> result = new ArrayList<>();

        Iterator<Team> iterator = submissions.iterator();
        while (iterator.hasNext()) {
            Team team = iterator.next();
            int count = 0;
            for (Student stud : team.getMembers()) {
                if (stud.getGPA() >= minGPA) {
                    count++;
                }
            }
            if (count > maxAllowed) {
                result.add(team);
                iterator.remove();
            }
        }


        return result.toArray(new Team[result.size()]);
    }
}
