import java.util.*;

public class Q3a {
    public static Team getMostPopularTeam(List<Team> teams) {
        if (teams == null || teams.isEmpty()) {
            return null;
        }
        Team mostPopular = teams.get(0);
        for (Team t : teams) {
            if (t.getMembers().length > mostPopular.getMembers().length) {
                mostPopular = t;
            }
        }
        return mostPopular;
    }
}
