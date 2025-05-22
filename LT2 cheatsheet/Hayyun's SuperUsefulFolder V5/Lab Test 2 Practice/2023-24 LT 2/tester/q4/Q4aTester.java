import java.util.*;

public class Q4aTester {
    public static int computeScore(char[][] expected, char[][] actual) {
        if (expected.length != actual.length) {
            return 0;
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i].length != actual[i].length) {
                return 0;
            }
        }
        int count = 0;
        for (int i = 0; i < expected.length; i++) {
            if (Arrays.compare(expected[i], actual[i]) == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int tcNum = 1;
        double score = 0;
        { // TC1
            int numRowsMatched = 0;
            int numRows = 0;
            try {
                char[][] block = { { 'X', 'X', 'X' } };
                char[][] expected = { { 'X' }, { 'X' }, { 'X' } };
                char[][] actual = Q4a.rotate(block);
                numRows = expected.length;
                numRowsMatched = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            double subTotal = 0;
            if (numRowsMatched == numRows) {
                subTotal += 0.8;
                score += subTotal;
            }
            System.out.printf("TC%d  :%.1f/0.7%n", tcNum++, subTotal);
        }
        { // TC2
            int numRowsMatched = 0;
            int numRows = 0;
            try {
                char[][] block = {
                        { 'X', 'E', 'E', 'E', 'E' },
                        { 'X', 'X', 'X', 'E', 'X' }
                };
                char[][] expected = {
                        { 'X', 'X' },
                        { 'X', 'E' },
                        { 'X', 'E' },
                        { 'E', 'E' },
                        { 'X', 'E' }

                };
                char[][] actual = Q4a.rotate(block);
                numRows = expected.length;
                numRowsMatched = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            double subTotal = 0;
            if (numRowsMatched == numRows) {
                subTotal += 0.7;
                score += subTotal;
            }  
            System.out.printf("TC%d  :%.1f/0.7%n", tcNum++, subTotal); 
        }
        { // TC3
            int numRowsMatched = 0;
            int numRows = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'X', 'E' },
                        { 'X', 'E', 'E', 'E' }
                };
                char[][] expected = { { 'X', 'X' }, { 'E', 'X' }, { 'E', 'X' }, { 'E', 'E' } };
                char[][] actual = Q4a.rotate(block);
                numRows = expected.length;
                numRowsMatched = computeScore(expected, actual);
            } catch (Throwable e) {
            }
            double subTotal = 0;
            if (numRowsMatched == numRows) {
                subTotal += 0.7;
                score += subTotal;
            }  
            System.out.printf("TC%d  :%.1f/0.7%n", tcNum++, subTotal);    
         }
        { // TC4
            int numRowsMatched = 0;
            int numRows = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' }
                };
                char[][] expected = { { 'X', 'X' }, { 'X', 'X' }, { 'X', 'E' }, { 'E', 'X' } };
                char[][] actual = Q4a.rotate(block);
                numRows = expected.length;
                numRowsMatched = computeScore(expected, actual);
            } catch (Throwable e) {
            }
            double subTotal = 0;
            if (numRowsMatched == numRows) {
                subTotal += 0.7;
                score += subTotal;
            }  
            System.out.printf("TC%d  :%.1f/0.7%n", tcNum++, subTotal);
        }
        { // TC5
            int numRows = 0;
            int numRowsMatched = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' } };
                char[][] expected = { { 'E', 'X', 'X', 'X' },
                        { 'X', 'E', 'X', 'X' } };

                char[][] actual = Q4a.rotate(Q4a.rotate(block));
                numRows = expected.length;
                numRowsMatched = computeScore(expected, actual);
            } catch (Throwable e) {
            }
            double subTotal = 0;
            if (numRowsMatched == numRows) {
                subTotal += 0.7;
                score += subTotal;
            }  
            System.out.printf("TC%d  :%.1f/0.7%n", tcNum++, subTotal);
        }
        { // TC6
            int numRows = 0;
            int numRowsMatched = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' } };
                char[][] expected = {
                        { 'X', 'E' },
                        { 'E', 'X' },
                        { 'X', 'X' },
                        { 'X', 'X' }
                };

                char[][] actual = Q4a.rotate(Q4a.rotate(Q4a.rotate(block)));
                numRows = expected.length;
                numRowsMatched = computeScore(expected, actual);
            } catch (Throwable e) {
            }
            double subTotal = 0;
            if (numRowsMatched == numRows) {
                subTotal += 0.7;
                score += subTotal;
            }  
            System.out.printf("TC%d  :%.1f/0.7%n", tcNum++, subTotal);
        }
        { // TC7
            int numRows = 0;
            int numRowsMatched = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' } };
                char[][] expected = {
                    { 'X', 'X', 'E', 'X' },
                    { 'X', 'X', 'X', 'E' } };

                char[][] actual = Q4a.rotate(Q4a.rotate(Q4a.rotate(Q4a.rotate(block))));
                numRows = expected.length;
                numRowsMatched = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            double subTotal = 0;
            if (numRowsMatched == numRows) {
                subTotal += 0.7;
                score += subTotal;
            }  
            System.out.printf("TC%d  :%.1f/0.7%n", tcNum++, subTotal);
        }
        System.out.printf("total:%.1f/5.0%n", score);
    }
}