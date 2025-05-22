
/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class PlayerComparator implements Comparator<Player> {
    public int getTitleRank(String title) {
        switch (title) {
            case ("pro"):
                return 1;
            case ("noob"):
                return 2;
            default:
                return 3;
        }
    }

    public int compare(Player p1, Player p2) {
        if (p1.getTitle() != p2.getTitle()) {
            int p1Rank = getTitleRank(p1.getTitle());
            int p2Rank = getTitleRank(p2.getTitle());
            return Integer.compare(p1Rank, p2Rank);
        }
        if(p1.getWins() != p2.getWins()) return Integer.compare(p2.getWins(), p1.getWins());

        String[] p1Name = p1.getName().split(" ");
        String p1LastName = p1Name[p1Name.length - 1];
        String[] p2Name = p2.getName().split(" ");
        String p2LastName = p2Name[p2Name.length - 1];

        if(!p1LastName.equals(p2LastName))return p1LastName.compareTo(p2LastName);

        return p1.getName().compareTo(p2.getName());

        // return 0;
    }
}
