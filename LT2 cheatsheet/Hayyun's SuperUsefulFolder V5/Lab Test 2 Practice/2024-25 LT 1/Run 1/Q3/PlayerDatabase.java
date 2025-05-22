/*
 * Name    :
 * Email ID:
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class PlayerDatabase {
    private ArrayList<Player> players;

    public PlayerDatabase(String pathname) {
        players = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(pathname))) {
            sc.nextLine();
            while (sc.hasNext()) {
                String line = sc.nextLine();
                //System.out.println(line);
                if (!line.contains("#") && !line.contains(",")) {
                    players = new ArrayList<>();
                    throw new IllegalArgumentException();
                } else if (line.charAt(0) != '#') {
                    Scanner lineSc = new Scanner(line);
                    lineSc.useDelimiter(",");

                    String name = lineSc.next();
                    String title = "";
                    if (!lineSc.hasNextInt()) {
                        title = lineSc.next();
                    }

                    int wins = 0;
                    try{
                        wins = lineSc.nextInt();
                    } catch(InputMismatchException e){
                        players = new ArrayList<>();
                        throw new IllegalArgumentException();
                    }
                    

                    players.add(new Player(name, title, wins));
                }

            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch(IllegalArgumentException e){
            System.out.println("File has wrong format");
        }
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }
}
