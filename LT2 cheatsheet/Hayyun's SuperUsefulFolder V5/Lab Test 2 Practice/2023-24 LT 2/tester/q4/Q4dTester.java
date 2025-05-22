import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q4dTester {
    // private static void updateBoard(char[][] board, char[][] tetromino, int x, int y) {
    //     for (int i = 0; i < tetromino.length; i++) {
    //         for (int j = 0; j < tetromino[i].length; j++) {
    //             if (tetromino[i][j] == 'X') {
    //                 board[x + i][y + j] = 'X';
    //             }
    //         }
    //     }
    // }

    // private static boolean isAvailable(char[][] board, char[][] piece, int x, int y) {
    //     for (int i = 0; i < piece.length; i++) {
    //         for (int j = 0; j < piece[i].length; j++) {
    //             // System.out.println("went in " + (x + i));
    //             if (piece[i][j] == 'X' && board[x + i][y + j] == 'X') {
    //                 // System.out.println("went in:" + (x+i) + "," + (y+j));
    //                 return false;
    //             }

    //         }
    //     }

    //     return true;
    // }

    // private static char[][] clearRows(char[][] board) {
    //     List<char[]> result = new ArrayList<>();
    //     for (char[] row : board) {
    //         boolean isFilled = true;
    //         for (int val : row) {
    //             if (val == 'E') {
    //                 isFilled = false;
    //                 break;
    //             }
    //         }
    //         if (!isFilled) {
    //             result.add(row);
    //         }
    //     }

    //     for (int i = result.size(); i < board.length; i++) {
    //         result.add(0, new char[] { 'E', 'E', 'E', 'E', 'E', 'E' });
    //     }
    //     return result.toArray(char[][]::new);
    // }

    // public static void dropBlock(char[][] board, char[][] tetromino, int col) {
    //     int possibleRow = -1;
    //     boolean isUpdated = false;
    //     for (int i = 0; i < board.length - tetromino.length + 1; i++) {
    //         if (isAvailable(board, tetromino, i, col)) {
    //             possibleRow = i;
    //             continue;
    //         } else {
    //             break;
    //         }
    //     }
    //     if (possibleRow == -1) {
    //         throw new AppException("Cannot fit");
    //     }
    //     updateBoard(board, tetromino, possibleRow, col);
    //     // for (int i = 0; i < board.length; i++) {
    //     //     System.out.println(Arrays.toString(board[i]));
    //     // }
    //     char[][] result = clearRows(board);
    //     System.arraycopy(result, 0, board, 0, board.length);

    // }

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
        double total = 0;
        { // TC1
            char[][] piece = {
                    { 'X', 'X', 'E' },
                    { 'E', 'X', 'X' }
            };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'X', 'E', 'E', 'E', 'E' },
                    { 'X', 'X', 'X', 'E', 'E', 'E' },
                    { 'X', 'X', 'X', 'X', 'E', 'X' }
            };
            double subTotal = 0;
            try {
                Q4d.dropBlock(board, piece, 0);
                int rowsMatched = computeScore(expected, board);
                int numRows = expected.length;
                if (numRows == rowsMatched) {
                    subTotal = 0.6;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%.1f/0.6%n", tcNum++, subTotal);
        }
        { // TC2
            char[][] piece = {
                    { 'X', 'X' },
                    { 'X', 'E' },
                    { 'X', 'E' }
            };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'E', 'E', 'X', 'X', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' }
            };
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' }
            };
            double subTotal = 0;
            try {
                Q4d.dropBlock(board, piece, 1);
                int rowsMatched = computeScore(expected, board);
                int numRows = expected.length;
                if (numRows == rowsMatched) {
                    subTotal = 0.6;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%.1f/0.6%n", tcNum++, subTotal);
        }

        { // TC3
            char[][] piece = {
                    { 'X', 'E' },
                    { 'X', 'X' },
                    { 'X', 'E' } };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'X', 'E', 'E', 'E', 'X', 'E' },
                    { 'X', 'X', 'X', 'E', 'E', 'X' }
            };
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'X', 'E', 'E' },
                    { 'E', 'E', 'E', 'X', 'X', 'E' },
                    { 'X', 'E', 'E', 'X', 'X', 'E' },
                    { 'X', 'X', 'X', 'E', 'E', 'X' }
            };
            double subTotal = 0;
            try {
                Q4d.dropBlock(board, piece, 3);
                int rowsMatched = computeScore(expected, board);
                int numRows = expected.length;
                if (numRows == rowsMatched) {
                    subTotal = 0.6;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%.1f/0.6%n", tcNum++, subTotal);
        }

        { // TC4
            char[][] piece = {
                    { 'X', 'X' },
                    { 'X', 'X' } };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'E', 'X', 'E', 'E', 'X', 'X' },
                    { 'X', 'X', 'E', 'E', 'X', 'X' },
                    { 'X', 'X', 'E', 'E', 'X', 'X' },
                    { 'X', 'X', 'E', 'E', 'X', 'X' }
            };
            char[][] expected = {
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'E' },
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'E', 'X', 'E', 'E', 'X', 'X' },
                    { 'X', 'X', 'E', 'E', 'X', 'X' }
            };
            double subTotal = 0;
            try {
                Q4d.dropBlock(board, piece, 2);
                int rowsMatched = computeScore(expected, board);
                int numRows = expected.length;
                if (numRows == rowsMatched) {
                    subTotal = 0.6;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%.1f/0.6%n", tcNum++, subTotal);
        }

        { // TC5
            char[][] piece = {
                    { 'X' },
                    { 'X' },
                    { 'X' },
                    { 'X' }
            };
            char[][] board = {
                    { 'E', 'E', 'E', 'E', 'E', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' },
                    { 'X', 'E', 'X', 'X', 'X', 'X' },
                    { 'X', 'X', 'E', 'X', 'X', 'X' },
                    { 'X', 'X', 'E', 'X', 'E', 'X' }
            };
            
            double subTotal = 0;
            try {
                Q4d.dropBlock(board, piece, 1);
            } catch (AppException e) {
                //System.out.println("Actual : " + e);
                if (e.getMessage().equals("Cannot fit")) {
                    subTotal = 0.6;
                    total += subTotal;
                }
            } catch (Throwable e) {
            }
            System.out.printf("TC%d  :%.1f/0.6%n", tcNum++, subTotal);
        }
        System.out.printf("total:%.1f/3.0%n", total);
    }
}