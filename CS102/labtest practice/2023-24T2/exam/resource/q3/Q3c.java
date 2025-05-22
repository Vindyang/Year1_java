/*
 * Name    :
 * Email ID:
 */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Q3c {

    public static Team[] removeInvalidTeams(Iterable<Team> teams, double minGPA, int maxAllowed) {
        List<Team> result = new ArrayList<>();
        Iterator<Team> iterator = teams.iterator();

        int index = 0;
        for (Team team : teams) {
            //get the members inside the team
            Student[] getTeamMem = team.getMembers();
            //if member gpa is more than or less than increment index
            for (int i = 0; i < getTeamMem.length; i++) {
                double getMemberGPA = getTeamMem[i].getGPA();
                if (getMemberGPA >= minGPA) {
                    index++;
                }
                
            }
            //if there are more student than the allowed add to the result list
            if (index > maxAllowed) {
                result.add(team);
            }
            //reset counter for next team
            index = 0;
        }

        while(iterator.hasNext()) {
            Team teamRemoval = iterator.next();
            for (Team t : result){
                //if original team is equals to invalid list
                //the iterator will remove the invalid list only returning the valid
                if (teamRemoval == t){
                    iterator.remove();
                }
            }
        }

        Team[] resultArray = result.toArray(new Team[result.size()]);
        return resultArray;
    }
}
 