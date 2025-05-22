/*
 * Name    :
 * Email ID:
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class PlayerDatabase {
    private ArrayList<Player> players;

    public PlayerDatabase(String pathname) {
        players = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(pathname))) {
            sc.nextLine();
            while (sc.hasNext()) {
                String row = sc.nextLine();
                if (!row.startsWith("#")) {
                    Scanner lineSc = new Scanner(row);
                    lineSc.useDelimiter(",");

                    String name = lineSc.next();
                    String title = "";
                    int wins = 0;
                    try{
                        if(!lineSc.hasNextInt()){
                            title = lineSc.next();
                        }
                        wins = lineSc.nextInt();
                    } catch (NoSuchElementException e){
                        players.clear();
                        throw new IllegalArgumentException();
                    }

                    players.add(new Player(name, title, wins));
                } 

            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IllegalArgumentException e){
            System.out.println("File has wrong format");
        }

    }

    public ArrayList<Player> getPlayers() {
        return players;
    }
}
