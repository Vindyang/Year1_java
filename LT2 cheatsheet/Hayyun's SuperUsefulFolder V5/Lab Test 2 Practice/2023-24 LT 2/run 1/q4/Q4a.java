import java.util.*;

public class Q4a {
    public static char[][] rotate(char[][] block) {
        int rows = block[0].length;
        int cols = block.length;

        char[][] result = new char[rows][cols];
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                result[i][j] = block[cols - j - 1][i];
            }
        }
        return result;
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
            System.out.printf("%-40s | %-40s | %-10s%n", Arrays.toString(expected[i]), Arrays.toString(actual[i]),
                    isRowOkay ? "OK" : "Not OK");
        }
        System.out.printf("Result:%s%n", hasPassed ? "Pass" : "Fail");
        System.out.println();
    }

    public static void main(String[] args) {
        int tcNum = 1;
        { // TC1
            char[][] block = { { 'X', 'X', 'X', 'X' } };
            char[][] expected = { { 'X' }, { 'X' }, { 'X' }, { 'X' } };
            char[][] actual = rotate(block);
            System.out.printf("TC%d%n", tcNum++);
            print(expected, actual);
        }
        { // TC2
            char[][] block = {
                    { 'X', 'E', 'E' },
                    { 'X', 'X', 'X' } };
            char[][] expected = { { 'X', 'X' }, { 'X', 'E' }, { 'X', 'E' } };
            char[][] actual = rotate(block);
            System.out.printf("TC%d%n", tcNum++);
            print(expected, actual);
        }
        { // TC3
            char[][] block = {
                    { 'X', 'X', 'X' },
                    { 'X', 'E', 'E' }
            };
            char[][] expected = { { 'X', 'X' }, { 'E', 'X' }, { 'E', 'X' } };
            char[][] actual = rotate(block);
            System.out.printf("TC%d%n", tcNum++);
            print(expected, actual);
        }
        { // TC4
            char[][] block = {
                    { 'E', 'X', 'E' },
                    { 'X', 'X', 'X' }
            };
            char[][] expected = { { 'X', 'E' }, { 'X', 'X' }, { 'X', 'E' } };
            char[][] actual = rotate(block);
            System.out.printf("TC%d%n", tcNum++);
            print(expected, actual);
        }
        { // TC5
            char[][] block = {
                    { 'E', 'X', 'E' },
                    { 'X', 'X', 'X' }
            };
            char[][] expected = {
                    { 'X', 'X', 'X' },
                    { 'E', 'X', 'E' }
            };
            char[][] actual = rotate(rotate(block));
            System.out.printf("TC%d%n", tcNum++);
            print(expected, actual);
        }
        { // TC6
            char[][] block = {
                    { 'E', 'X', 'E' },
                    { 'X', 'X', 'X' }
            };
            char[][] expected = {
                    { 'E', 'X' },
                    { 'X', 'X' },
                    { 'E', 'X' }
            };
            char[][] actual = rotate(rotate(rotate(block)));
            System.out.printf("TC%d%n", tcNum++);
            print(expected, actual);
        }
        { // TC7
            char[][] block = {
                    { 'E', 'X', 'E' },
                    { 'X', 'X', 'X' }
            };
            char[][] expected = {
                    { 'E', 'X', 'E' },
                    { 'X', 'X', 'X' }
            };
            char[][] actual = rotate(rotate(rotate(rotate(block))));
            System.out.printf("TC%d%n", tcNum++);
            print(expected, actual);
        }
    }
}
