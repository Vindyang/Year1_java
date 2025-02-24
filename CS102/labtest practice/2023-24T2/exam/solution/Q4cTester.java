import java.util.*;
import java.io.*;

public class Q4cTester {

    public static int calculateScore(char[][] expected, char[][] actual) {
        if (expected.length != actual.length) {
            return 0;
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i].length != actual[i].length) {
                return 0;
            }
        }

        int count = 0;
        for (int i = 0; i < expected.length; ++i) {
            if (Arrays.compare(expected[i], actual[i]) == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        {  // TC1
            try {
                char[][] actual = Q4c.readFromFile("data/board1.txt");
                char[][] expected = {
                        { 'E', 'E', 'X', 'X', 'X', 'E', 'E' },
                        { 'X', 'X', 'E', 'E', 'E', 'X', 'X' },
                        { 'X', 'X', 'X', 'E', 'E', 'X', 'X' },
                        { 'E', 'E', 'E', 'E', 'E', 'X', 'X' },
                        { 'E', 'X', 'X', 'X', 'E', 'E', 'X' }
                };
                int total = expected.length;
                System.out.print("," + calculateScore(expected, actual)/total * 0.6);
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        { // TC2
            try {
                char[][] actual = Q4c.readFromFile("data/board2.txt");
                char[][] expected = {
                        { 'E', 'E', 'X', 'X', 'X', 'X' },
                        { 'E', 'E', 'E', 'E', 'E', 'E' },
                        { 'E', 'E', 'E', 'E', 'E', 'E' },
                        { 'X', 'X', 'E', 'X', 'X', 'E' }
                };
                int total = expected.length;
                System.out.print("," + calculateScore(expected, actual)/total * 0.6);
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        { // TC3
            int count = 0;
            try {
                Q4c.readFromFile("data/whatever.txt");
            } catch (AppException e) {
                if (e.getMessage().equals("Missing file") && e.getCause() instanceof FileNotFoundException) {
                    count++;
                } 
            }
            System.out.print("," + count * 0.3);
        }

        { // TC4
            int score = 0;
            try {
                char[][] actual = Q4c.readFromFile("data/invalid-char.txt");

            } catch (AppException e) {
                if (e.getMessage().equals("Invalid character: EEEEES")) {
                    score += 1;
                } 
            }
            System.out.print("," + score * 0.3);
        }
        { // TC5
            int score = 0;
            try {
                Q4c.readFromFile("data/invalid-empty.txt");
            } catch (AppException e) {
                if (e.getMessage().equals("Empty line")) {
                    score++;
                } 
            }
            System.out.print("," + score * 0.3);
        }
        { // 6
            try {
                char[][] actual = Q4c.readFromFile("data/valid-trailing.txt");
                char[][] expected = {
                        { 'E', 'E', 'X', 'X', 'X', 'E', 'E' },
                        { 'X', 'X', 'E', 'E', 'E', 'X', 'X' },
                        { 'X', 'X', 'X', 'E', 'E', 'X', 'X' },
                        { 'E', 'E', 'E', 'E', 'E', 'X', 'X' },
                        { 'E', 'X', 'X', 'X', 'E', 'E', 'X' }
                };
                int total = expected.length;
                System.out.print("," + calculateScore(expected, actual) / total * 0.3);
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        { // TC7
            int count = 0;
           try {
               Q4c.readFromFile("data/invalid-line.txt");
           } catch (AppException e) {
               if (e.getMessage().equals("Invalid line: 6E6") ) {
                   count += 1;
               } 
           }
           System.out.print("," + count * 0.3);
       }
       { // TC8
            int count = 0;
           try {
               Q4c.readFromFile("data/varying-col.txt");
           } catch (AppException e) {
               if (e.getMessage().equals("Varying columns")) {
                   count += 1;
               } 
           }
           System.out.print("," + count * 0.3);
       }
    }
}
