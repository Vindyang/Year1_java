import java.util.*;

public class Q4d {
    private static void updateBoard(char[][] board, char[][] tetromino, int x, int y) {
        for (int i = 0; i < tetromino.length; i++) {
            for (int j = 0; j < tetromino[i].length; j++) {
                if (tetromino[i][j] == 'X') {
                    board[x + i][y + j] = 'X';
                }
            }
        }
    }

    private static boolean isAvailable(char[][] board, char[][] piece, int x, int y) {
        for (int i = 0; i < piece.length; i++) {
            for (int j = 0; j < piece[i].length; j++) {
                if (piece[i][j] == 'X' && board[x + i][y + j] == 'X') {
                    return false;
                }
            }
        }

        return true;
    }

    private static char[][] clearRows(char[][] board) {
        List<char[]> result = new ArrayList<>();
        for (char[] row : board) {
            boolean isFilled = true;
            for (int val : row) {
                if (val == 'E') {
                    isFilled = false;
                    break;
                }
            }
            if (!isFilled) {
                result.add(row);
            }
        }

        for (int i = result.size(); i < board.length; i++) {
            result.add(0, new char[] { 'E', 'E', 'E', 'E', 'E', 'E' });
        }
        return result.toArray(char[][]::new);
    }

    public static void dropBlock(char[][] board, char[][] tetromino, int col) {
        int possibleRow = -1;
        boolean isUpdated = false;
        for (int i = 0; i < board.length - tetromino.length + 1; i++) {
            if (isAvailable(board, tetromino, i, col)) {
                possibleRow = i;
                continue;
            } else {
                break;
            }
        }
        if (possibleRow == -1) {
            throw new AppException("Cannot fit");
        }
        updateBoard(board, tetromino, possibleRow, col);
        // for (int i = 0; i < board.length; i++) {
        //     System.out.println(Arrays.toString(board[i]));
        // }
        char[][] result = clearRows(board);
        System.arraycopy(result, 0, board, 0, board.length);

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
