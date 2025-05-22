import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class Q3Marker {

    private static int totalMark = 0;
    private static PrintStream writer;

    public static void main(String[] args) 
    throws IOException {

        testB1();
        testB2();
        testB3();
        testB4();
        testB5();

        testA1();
        testA2();
        testA3();
        testA4();
        testA5();
        testA6();

        // Write total mark for this question
        String outputFilename = "../q3mark.txt";
        boolean append = false;
        writer = new PrintStream(new FileOutputStream(outputFilename, append));
        System.out.println(totalMark);
        writer.println(totalMark);
        writer.close();
    }

    // Standard test: Simple case (file with standard names, everyone has title and wins;
    // no comments and no issues)
    public static void testA1() {
        try {
            String filename = "players05.txt";
            PlayerDatabase pd = new PlayerDatabase(filename);
            ArrayList<Player> players = pd.getPlayers();

            // Sort in ascending order of name
            Collections.sort(players);

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Elise Tan,noob,4], [Fred Tendulkar,pro,9], [Grace Osman,pro,8], [Harry Jones,noob,1]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 1;
            } else {
                System.out.println("testA1 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA1 failed:");
            e.printStackTrace();
        }
    }

    // Test player with no title
    public static void testA2() {
        try {
            String filename = "players06.txt";
            PlayerDatabase pd = new PlayerDatabase(filename);
            ArrayList<Player> players = pd.getPlayers();

            // Sort in ascending order of name
            Collections.sort(players);

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Elise Tan,noob,4], [Fred Tendulkar,,9], [Grace Osman,pro,8], [Harry Jones,noob,1]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 1;
            } else {
                System.out.println("testA2 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA2 failed:");
            e.printStackTrace();
        }
    }

    // Test file with comments
    public static void testA3() {
        try {
            String filename = "players07.txt";
            PlayerDatabase pd = new PlayerDatabase(filename);
            ArrayList<Player> players = pd.getPlayers();

            // Sort in ascending order of name
            Collections.sort(players);

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Elise Tan,noob,4], [Fred Tendulkar,pro,9], [Grace Osman,pro,8], [Harry Jones,noob,1], [Isabel Wong,noob,3]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 1;
            } else {
                System.out.println("testA3 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA3 failed:");
            e.printStackTrace();
        }
    }

    // Test player with no title and no wins:
    // Should result in error message "File has wrong format" 
    public static void testA4() {
        try {
            System.out.println("testA4 should print:");
            System.out.println("\tFile has wrong format");
            System.out.print("\t");

            String filename = "players08.txt";
            PlayerDatabase pd = new PlayerDatabase(filename);

            // Error message "File has wrong format" should be printed;
            // this was manually checked

        } catch (Exception e) {
            System.out.println("testA4 failed:");
            e.printStackTrace();
        } finally {
            System.out.println("End testA4");
        }
    }

    // Test player with non-numeric wins:
    // Should result in error message "File has wrong format" 
    public static void testA5() {
        try {
            System.out.println("testA5 should print:");
            System.out.println("\tFile has wrong format");
            System.out.print("\t");

            String filename = "players09.txt";
            PlayerDatabase pd = new PlayerDatabase(filename);

            // Error message "File has wrong format" should be printed;
            // this was manually checked

        } catch (Exception e) {
            System.out.println("testA5 failed:");
            e.printStackTrace();
        } finally {
            System.out.println("End testA5");
        }
    }

    // Test non-existent file:
    // Should result in error message "File not found" 
    public static void testA6() {
        try {
            System.out.println("testA6 should print:");
            System.out.println("\tFile not found");
            System.out.print("\t");

            String filename = "thisfiledoesntexist.txt";
            PlayerDatabase pd = new PlayerDatabase(filename);

            // Error message "File not found" should be printed;
            // this was manually checked

        } catch (Exception e) {
            System.out.println("testA6 failed:");
            e.printStackTrace();
        } finally {
            System.out.println("End testA6");
        }
    }

    // Standard test: All players with title and non-equal wins
    public static void testB1() {
        try {
            ArrayList<Player> players = new ArrayList<Player>();
            
            players.add(new Player("Indy Lee","noob",2));
            players.add(new Player("Jenny Anand","pro",1));
            players.add(new Player("Ken Abdul","pro",9));
            players.add(new Player("Lisa Ahmad","noob",7));
            players.add(new Player("Mark Taylor","noob",8));
            players.add(new Player("Natalie Chan","pro",5));
    
            players.sort(new PlayerComparator());

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Ken Abdul,pro,9], [Natalie Chan,pro,5], [Jenny Anand,pro,1], [Mark Taylor,noob,8], [Lisa Ahmad,noob,7], [Indy Lee,noob,2]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 2;
            } else {
                System.out.println("testB1 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB1 failed:");
            e.printStackTrace();
        }
    }

    // Test some players with no title
    public static void testB2() {
        try {
            ArrayList<Player> players = new ArrayList<Player>();
            
            players.add(new Player("Indy Lee","noob",2));
            players.add(new Player("Jenny Anand","pro",1));
            players.add(new Player("Ken Abdul","pro",9));
            players.add(new Player("Lisa Ahmad","noob",7));
            players.add(new Player("Mark Taylor","",8));
            players.add(new Player("Natalie Chan","",5));
    
            players.sort(new PlayerComparator());

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Ken Abdul,pro,9], [Jenny Anand,pro,1], [Lisa Ahmad,noob,7], [Indy Lee,noob,2], [Mark Taylor,,8], [Natalie Chan,,5]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 1;
            } else {
                System.out.println("testB2 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB2 failed:");
            e.printStackTrace();
        }
    }

    // Test some players with same wins
    public static void testB3() {
        try {
            ArrayList<Player> players = new ArrayList<Player>();
            
            players.add(new Player("Indy Lee","noob",2));
            players.add(new Player("Jenny Anand","pro",9));
            players.add(new Player("Ken Abdul","pro",9));
            players.add(new Player("Lisa Ahmad","noob",2));
            players.add(new Player("Mark Taylor","noob",8));
            players.add(new Player("Natalie Chan","pro",5));
    
            players.sort(new PlayerComparator());

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Ken Abdul,pro,9], [Jenny Anand,pro,9], [Natalie Chan,pro,5], [Mark Taylor,noob,8], [Lisa Ahmad,noob,2], [Indy Lee,noob,2]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 1;
            } else {
                System.out.println("testB3 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB3 failed:");
            e.printStackTrace();
        }
    }

    // Test some players with same wins and family name
    public static void testB4() {
        try {
            ArrayList<Player> players = new ArrayList<Player>();
            
            players.add(new Player("Indy Lee","noob",11));
            players.add(new Player("Mark Anand","pro",8));
            players.add(new Player("Ken Anand","pro",9));
            players.add(new Player("Jenny Anand","pro",9));
            players.add(new Player("Lisa Anand","pro",2));
            players.add(new Player("Natalie Abraham","pro",10));
            players.add(new Player("Oscar Anand","pro",9));
            players.add(new Player("Penny Anand","pro",9));
    
            players.sort(new PlayerComparator());

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Natalie Abraham,pro,10], [Jenny Anand,pro,9], [Ken Anand,pro,9], [Oscar Anand,pro,9], [Penny Anand,pro,9], [Mark Anand,pro,8], [Lisa Anand,pro,2], [Indy Lee,noob,11]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 1;
            } else {
                System.out.println("testB4 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB4 failed:");
            e.printStackTrace();
        }
    }

    // Test some players with 3 word names, with same wins and family name
    public static void testB5() {
        try {
            ArrayList<Player> players = new ArrayList<Player>();
            
            players.add(new Player("Indy Lee","noob",11));
            players.add(new Player("Mark Anand","pro",8));
            players.add(new Player("Ken Peter Anand","pro",9));
            players.add(new Player("Jenny Anand","pro",9));
            players.add(new Player("Lisa Olivia Anand","pro",2));
            players.add(new Player("Natalie Abraham","pro",10));
    
            players.sort(new PlayerComparator());

            // What the list actually looks like
            String result = players.toString();

            // What the list should look like
            String correctResult = "[[Natalie Abraham,pro,10], [Jenny Anand,pro,9], [Ken Peter Anand,pro,9], [Mark Anand,pro,8], [Lisa Olivia Anand,pro,2], [Indy Lee,noob,11]]";

            int mark = 0;
            if (players.toString().equals(correctResult)) {
                mark = 1;
            } else {
                System.out.println("testB5 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB5 failed:");
            e.printStackTrace();
        }
    }
}
