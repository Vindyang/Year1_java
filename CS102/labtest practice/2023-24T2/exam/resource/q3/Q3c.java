/*
 * Name    :
 * Email ID:
 */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Q3c {

    public static Team[] removeInvalidTeams(Iterable<Team> teams, double minGPA, int maxAllowed) {
        //store the invalid teams
        List<Team> invalidTeams = new ArrayList<>();
        //iterate through each of the teams
        Iterator<Team> iter = teams.iterator();

        while(iter.hasNext()) {
            Team team = iter.next();
            //if the invalid method return true it will add to the invalid team list
            //it will remove it from the original team list
            if (isInvalid(team, minGPA, maxAllowed)) {
                invalidTeams.add(team);
                iter.remove();
            }
        }
        return invalidTeams.toArray(new Team[invalidTeams.size()]);
    }

    private static boolean isInvalid(Team team, double minGPA, int maxAllowed) {
        int count = 0;
        //loop through all of the student inside team
        for(var student : team.getMembers()) {
            //if gpa higher or equals than maxallowed it will add to count
            if (student.getGPA() >= minGPA) 
                count++;
            
        }
        //if the number of count is more than what was allowed it will return true (invalid) 
        return count > maxAllowed;
    }
}
 