import java.io.*;
import java.util.*;

public class PlayerDatabase {
    private ArrayList<Player> players = new ArrayList<>();
    
    public PlayerDatabase(String pathname) {
        try (Scanner sc = new Scanner(new File(pathname))) {
            // skip the first line
            sc.nextLine();

            while (sc.hasNext()) {
                String line = sc.nextLine();
                
                // skip the comment lines
                if (line.startsWith("#")) {
                    continue;
                }

                String[] values = line.split(",");

                // if the number of fields is not 2 or 3, print error and return
                if (values.length != 2 && values.length != 3) {
                    // a bit awkward but that is the only way to centralize the
                    // handling logic
                    throw new Exception(); 
                }

                // first value is name, last value is wins
                String name = values[0];
                int wins = Integer.parseInt(values[values.length - 1]);
                
                // if 3 values, then the 2nd field is title
                String title = "";
                if (values.length == 3) {
                    title = values[1];
                }
                players.add(new Player(name, title, wins));
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (Exception e) {
            System.out.println("File has wrong format");
            players.clear();
        }
        // Write your code here
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }
}
