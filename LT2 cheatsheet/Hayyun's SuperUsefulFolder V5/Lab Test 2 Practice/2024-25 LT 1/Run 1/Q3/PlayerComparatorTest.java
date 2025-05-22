// DO NOT EDIT

import java.util.ArrayList;

public class PlayerComparatorTest {

    public static void main(String[] args) {

        ArrayList<Player> players = new ArrayList<Player>();
        
        players.add(new Player("Amy Singh","pro",5));
        players.add(new Player("Ben Lee","noob",3));
        players.add(new Player("Cindy Watson","noob",6));
        players.add(new Player("Dan Isham","pro",4));
        players.add(new Player("Evelyn Ti Chan","pro",5));
        players.add(new Player("Frank Tan","",1));
        players.add(new Player("Glenda Mary Smith","noob",0));
        players.add(new Player("Henry Watson","noob",6));

        players.sort(new PlayerComparator());

        for (Player p : players) {
            System.out.println(p.toString());
        }
    }
}
