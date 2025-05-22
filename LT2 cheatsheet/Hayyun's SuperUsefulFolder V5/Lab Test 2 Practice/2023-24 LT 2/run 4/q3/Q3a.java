/*
 * Name    :
 * Email ID:
 */
import java.util.List;
public class Q3a {
    public static Team getMostPopularTeam(List<Team> teams) {
        Team result = null;
        if(teams == null) return result;

        for(Team team : teams){
            if(result == null || team.getMembers().length > result.getMembers().length){
                result = team;
            }
        }

        return result;
    }

}
