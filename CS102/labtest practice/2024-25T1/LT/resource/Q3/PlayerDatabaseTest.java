// DO NOT EDIT

import java.util.ArrayList;

public class PlayerDatabaseTest {

    public static void main(String[] args) {

        String[] filenameList = {"notfound.txt", "players1.txt", "players2.txt", "players3.txt", "players4.txt"};
  
        for (int i = 0; i < filenameList.length; i++) {
            String filename = filenameList[i];
            System.out.println("=== " + (i + 1) + ": Loading " + filename + " ===");

            PlayerDatabase pd = new PlayerDatabase(filename);
            ArrayList<Player> players = pd.getPlayers();
  
            for (Player p : players) {
                System.out.println(p.toString());
            }  
            System.out.println();  
        }
    }    
}
