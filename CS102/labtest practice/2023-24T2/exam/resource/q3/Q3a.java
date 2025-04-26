/*
 * Name    :
 * Email ID:
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;

public class Q3a {
    public static Team getMostPopularTeam(List<Team> teams) {

        if (teams == null || teams.isEmpty()) {
            return null; 
        }
        
        Team largestCount = teams.get(0); 
        Student[] maxCount = largestCount.getMembers();
        
        for (int i = 1; i < teams.size(); i++) {
            Team current = teams.get(i);
            Student[] currentCount = current.getMembers();

            if (currentCount.length > maxCount.length) {
                largestCount = current;
                maxCount = currentCount;
        }
    }
        return largestCount;   
    }
}