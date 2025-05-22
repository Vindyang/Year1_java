import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q4d {

    public static void dropBlock(char[][] board, char[][] block, int col) {
    }


    public static void print(char[][] expected, char[][] actual) {
        System.out.printf("%-40s | %-40s | %-10s%n", "Expected:", "Actual:", "Status");
        boolean hasPassed = true;
        for (int i = 0; i < expected.length; i++) {
            boolean isRowOkay = true;
            if (Arrays.compare(expected[i], actual[i]) != 0) {
                hasPassed = false;
                isRowOkay = false;
            }
            System.out.printf("%-40s | %-40s | %-10s%n", Arrays.toString(expected[i]), Arrays.toString(actual[i]), isRowOkay ? "OK" : "Not OK");
        }
        for (int i = expected.length; i < actual.length; i++) {
            System.out.printf("%-40s | %-40s | %-10s%n", " ", Arrays.toString(actual[i]), "Not OK");
        }
        System.out.printf("Result:%s%n", hasPassed ? "Pass" : "Fail");
        System.out.println();
    }

    public static void main(String[] args) {
        int tcNum = 1;
        { // TC1
            char[][] piece = {
                    { 'E', 'X', 'X' },
                    { 'X', 'X', 'E' } };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'X', 'X', 'E', 'E', 'E' },
                    { 'X', 'X', 'E', 'E', 'E', 'E' },
                    { 'X', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            dropBlock(board, piece, 0);
            System.out.printf("TC%d:%n", tcNum++);
            print(expected, board);
        }
        { // TC2
            char[][] piece = {
                    { 'E', 'X', 'X' },
                    { 'X', 'X', 'E' } };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'X', 'X', 'E', 'E' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            dropBlock(board, piece, 1);
            System.out.printf("TC%d:%n", tcNum++);
            print(expected, board);
        }

        { // TC3
            char[][] piece = {
                    { 'X', 'X' },
                    { 'X', 'X' } };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            dropBlock(board, piece, 1);
            System.out.printf("TC%d:%n", tcNum++);
            print(expected, board);
        }

        { // TC4
            char[][] piece = {
                    { 'X', 'X' },
                    { 'X', 'X' } };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'E', 'E', 'X', 'E', 'X' }
            };
            char[][] expected = {
                    { 'E', 'X', 'X', 'E', 'E', 'X' },
                    { 'E', 'X', 'X', 'E', 'E', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'E', 'E', 'X', 'E', 'X' }
            };
            dropBlock(board, piece, 1);
            System.out.printf("TC%d:%n", tcNum++);
            print(expected, board);
        }


        { // TC5
            char[][] piece = {
                    { 'X', 'X' },
                    { 'X', 'X' } };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'E', 'E', 'X', 'E', 'X' }
            };
            System.out.printf("TC%d:%n", tcNum++);
            System.out.println("Expected: AppException: Cannot fit");
            try {
                dropBlock(board, piece, 1);
            } catch (AppException e) {
                System.out.println("Actual  : " + e);
                if (e.getMessage().equals("Cannot fit") ) {
                    System.out.println("Result:Pass");
                } else {
                    System.out.println("Result:Fail");
                }
            }
        }
    }
}