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
        double total = 0;
        int tcNum = 0;
        {  // TC1
            double subTotal = 0;
            try {
                char[][] actual = Q4c.readFromFile("data/board1.txt");
                char[][] expected = {
                        { 'E', 'E', 'X', 'X', 'X', 'E', 'E' },
                        { 'X', 'X', 'E', 'E', 'E', 'X', 'X' },
                        { 'X', 'X', 'X', 'E', 'E', 'X', 'X' },
                        { 'E', 'E', 'E', 'E', 'E', 'X', 'X' },
                        { 'E', 'X', 'X', 'X', 'E', 'E', 'X' }
                };
                int expectedSubTotal = expected.length;
                subTotal += calculateScore(expected, actual)/expectedSubTotal * 0.6;
                total += subTotal;
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%.1f/0.6%n", tcNum++, subTotal);
        }
        { // TC2
            double subTotal = 0;
            try {
                char[][] actual = Q4c.readFromFile("data/board2.txt");
                char[][] expected = {
                        { 'E', 'E', 'X', 'X', 'X', 'X' },
                        { 'E', 'E', 'E', 'E', 'E', 'E' },
                        { 'E', 'E', 'E', 'E', 'E', 'E' },
                        { 'X', 'X', 'E', 'X', 'X', 'E' }
                };
                int expectedSubTotal = expected.length;
                subTotal = calculateScore(expected, actual)/expectedSubTotal * 0.6;     
                total += subTotal;           
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%.1f/0.6%n", tcNum++, subTotal);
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
            double subTotal = count * 0.3;
            total += subTotal;
            System.out.printf("TC%d  :%.1f/0.3%n", tcNum++, subTotal);
        }

        { // TC4
            int count = 0;
            try {
                char[][] actual = Q4c.readFromFile("data/invalid-char.txt");
            } catch (AppException e) {
                if (e.getMessage().equals("Invalid character: EEEEES")) {
                    count += 1;
                } 
            }
            double subTotal = count * 0.3;
            total += subTotal;
            System.out.printf("TC%d  :%.1f/0.3%n", tcNum++, subTotal);
        }
        { // TC5
            int count = 0;
            try {
                Q4c.readFromFile("data/invalid-empty.txt");
            } catch (AppException e) {
                if (e.getMessage().equals("Empty line")) {
                    count++;
                } 
            }
            double subTotal = count * 0.3;
            total += subTotal;
            System.out.printf("TC%d  :%.1f/0.3%n", tcNum++, subTotal);
        }
        { // 6
            double subTotal = 0;
            try {
                char[][] actual = Q4c.readFromFile("data/valid-trailing.txt");
                char[][] expected = {
                        { 'E', 'E', 'X', 'X', 'X', 'E', 'E' },
                        { 'X', 'X', 'E', 'E', 'E', 'X', 'X' },
                        { 'X', 'X', 'X', 'E', 'E', 'X', 'X' },
                        { 'E', 'E', 'E', 'E', 'E', 'X', 'X' },
                        { 'E', 'X', 'X', 'X', 'E', 'E', 'X' }
                };
                int expectedSubTotal = expected.length;
                subTotal = calculateScore(expected, actual) / expectedSubTotal * 0.3;
                total += subTotal;
            } catch (Throwable e) {
                System.out.print(",0");
            }
            System.out.printf("TC%d  :%.1f/0.3%n", tcNum++, subTotal);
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
           double subTotal = count * 0.3;
           total += subTotal;
           System.out.printf("TC%d  :%.1f/0.3%n", tcNum++, subTotal);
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
           double subTotal = count * 0.3;
           total += subTotal;
           System.out.printf("TC%d  :%.1f/0.3%n", tcNum++, subTotal);
        }
        System.out.printf("total:%.1f/3.0%n", total);
    }
}
