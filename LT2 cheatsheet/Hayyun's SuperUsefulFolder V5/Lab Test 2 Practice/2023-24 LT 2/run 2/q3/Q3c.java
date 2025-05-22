/*
 * Name    :
 * Email ID:
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Q3c {

    public static Team[] removeInvalidTeams(Iterable<Team> submissions, double minGPA, int maxAllowed) {
        List<Team> temp = new ArrayList<>();
        if(submissions == null) return null;

        Iterator<Team> iterator = submissions.iterator();
        while(iterator.hasNext()){
            Team team = iterator.next();
            int count = 0;
            for(Student stud : team.getMembers()){
                if(stud.getGPA() >= minGPA){
                    count++;
                }
            }
            if(count > 2){
                temp.add(team);
                iterator.remove();
            }
        }

        Team[] result = temp.toArray(new Team[0]);

        return result;
    }
}
