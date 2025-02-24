import java.util.*;
import java.io.*;

public class Q4c {
    public static char[][] readFromFile(String filename) {
        List<char[]> lines = new ArrayList<>();

        try (Scanner sc = new Scanner (new File(filename))) {
            while (sc.hasNext()) {
                String line = sc.nextLine();
                if (line.trim().isEmpty()) {
                    throw new AppException("Empty line");
                }
                lines.add(expand(line).toCharArray());
            }
        } catch (IOException e) {
            throw new AppException("Missing file", e);
        }
        int required = lines.get(0).length;
        for (char[] arr : lines) {
            if (arr.length != required) {
                throw new AppException("Varying columns");
            }
        }
        return lines.toArray(char[][]::new);
    }

    private static String expand(String line) {
        StringBuilder result = new StringBuilder();
        StringBuilder accum = new StringBuilder();
        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);
            if (Character.isDigit(current)) {
                accum.append(current);
            } else {
                int count = 1;
                if (!accum.isEmpty()) {
                    count = Integer.parseInt(accum.toString());
                }
                if ("XE".indexOf(current) == -1) {
                    throw new AppException("Invalid character: " + line);
                }
                result.append(String.valueOf(current).repeat(Math.max(0, count)));
                // reset to ""
                accum = new StringBuilder();
            }
        }
        if (!accum.isEmpty()) {
            throw new AppException("Invalid line: " + line);
        }
        return result.toString();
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
            System.out.printf("TC%d%n", tcNum++);
            char[][] actual = readFromFile("data/board1.txt");
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'E', 'E', 'X', 'E', 'E' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'X', 'X', 'X', 'X', 'E' }
            };
            print(expected, actual);
        }
        { // TC2
            System.out.printf("TC%d%n", tcNum++);
            char[][] actual = readFromFile("data/board2.txt");
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E' }, // 12E
                    { 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E' }, // 11EE
                    { 'E', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'E' }, // E10XE
                    { 'X', 'E', 'E', 'E', 'E', 'X', 'X', 'X', 'X', 'X', 'X', 'X' }, // XE2EE7X
                    { 'E', 'E', 'E', 'E', 'E', 'X', 'X', 'X', 'X', 'X', 'E', 'E' }, // 5E5X2E
                    { 'E', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X' }, // E11X
                    { 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'E', 'X', 'X', 'X', 'X' } // EEEEEEEEXXXX
            };
            print(expected, actual);
        }
        { // TC3
            try {
                System.out.printf("TC%d:Exception - missing file%n", tcNum++);
                System.out.println("Expected: AppException: Missing file, class java.io.FileNotFoundException");
                readFromFile("null.txt");
                System.out.println("Result:Fail");
            } catch (AppException e) {
                System.out.println("Actual  : " + e + ", " + e.getCause().getClass());
                if (e.getMessage().equals("Missing file") && e.getCause() instanceof FileNotFoundException) {
                    System.out.println("Result:Pass");
                } else {
                    System.out.println("Result:Fail");
                }
            }
            System.out.println();
        }
        { // TC4
            try {
                System.out.printf("TC%d:Exception - Invalid character%n", tcNum++);
                System.out.println("Expected:AppException: Invalid character: X2E1X2K");
                readFromFile("data/invalidChar.txt");
                System.out.println("Result:Fail");
            } catch (AppException e) {
                System.out.println("Actual : " + e);
                if (e.getMessage().equals("Invalid character: X2E1X2K") ) {
                    System.out.println("Result:Pass");
                } else {
                    System.out.println("Result:Fail");
                }
            }
            System.out.println();
        }
        { // TC5
            try {
                System.out.printf("TC%d:Exception - Empty lines in between %n", tcNum++);
                System.out.println("Expected:AppException: Empty line");
                readFromFile("data/invalidEmptyLineInBtw.txt");
                System.out.println("Result:Fail");
            } catch (AppException e) {
                System.out.println("Actual  :" + e);
                if (e.getMessage().equals("Empty line") ) {
                    System.out.println("Result:Pass");
                } else {
                    System.out.println("Result:Fail");
                }
            }
            System.out.println();
        }
        { // TC6
            System.out.printf("TC%d - Valid trailing empty lines%n", tcNum++);
            char[][] actual = readFromFile("data/validTrailingEmptyLines.txt");
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'X', 'X', 'X', 'X', 'E' }
            };
            print(expected, actual);
        }
        { // TC7
            try {
                System.out.printf("TC%d:Exception- Invalid line format%n", tcNum++);
                System.out.println("Expected:AppException: Invalid line: X6");
                readFromFile("data/invalidLine.txt");
                System.out.println("Result:Fail");
            } catch (AppException e) {
                System.out.println("Actual  :" + e);
                if (e.getMessage().equals("Invalid line: X6") ) {
                    System.out.println("Result:Pass");
                } else {
                    System.out.println("Result:Fail");
                }
            }
            System.out.println();
        }
        { // TC8
            try {
                System.out.printf("TC%d:Exception%n", tcNum++);
                System.out.println("Expected:AppException: Varying columns");
                readFromFile("data/varyingCol.txt");
                System.out.println("Result:Fail");
            } catch (AppException e) {
                System.out.println("Actual  :" + e);
                if (e.getMessage().equals("Varying columns")) {
                    System.out.println("Result:Pass");
                } else {
                    System.out.println("Result:Fail");
                }
            }
            System.out.println();
        }
    }

}
