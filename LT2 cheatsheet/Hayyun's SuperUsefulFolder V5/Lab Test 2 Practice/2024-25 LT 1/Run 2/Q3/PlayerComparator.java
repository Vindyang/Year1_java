
/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class PlayerComparator implements Comparator<Player> {
    public int getTitleRank(String title){
        int rank = 0;
        if(title.equals("pro")){
            rank = 1;
        } else if(title.equals("noob")){
            rank = 2;
        } else{
            rank = 3;
        }

        return rank;
    }

    public int compare(Player p1, Player p2) {
        if(!p1.getTitle().equals(p2.getTitle())){
            int p1Rank = getTitleRank(p1.getTitle());
            int p2Rank = getTitleRank(p2.getTitle());
            return Integer.compare(p1Rank, p2Rank);
        }
        if(p1.getWins() != p2.getWins()){
            return Integer.compare(p2.getWins(), p1.getWins());
        }

        String[] nameList1 = p1.getName().split(" ");
        String lastName1 = nameList1[nameList1.length-1];
        String[] nameList2 = p2.getName().split(" ");
        String lastName2 = nameList2[nameList2.length-1];

        if(!lastName1.equals(lastName2)){
            return lastName1.compareTo(lastName2);
        }
        return p1.getName().compareTo(p2.getName());
    }
}
