import java.util.Arrays;

public class SuperUseful2DArrays {
    public static void main(String[] args) {
        { // 1. Initialization

            // Empty 2D array
            int[][] matrix = new int[3][4]; // 3 rows, 4 columns (default 0)

            // 2D array with preset data
            int[][] presetMatrix = {
                    { 1, 2, 3 },
                    { 4, 5, 6 },
                    { 7, 8, 9 }
            };

            String[][] arr5 = {
                {"a", "b"},
                {"c", "d", "e"},
                {"f"}
            };

            String[][] arr2D = new String[][] { { "a" } };

            // 2. Accessing Elements
            int value = presetMatrix[1][2]; // Row 1, Column 2 -> 6
            System.out.println("Value at (1,2): " + value);

            // 3. Changing Elements
            presetMatrix[0][0] = 99;
            System.out.println("After change: " + presetMatrix[0][0]); // 99

            // 4. Loop through 2D array

            // Regular nested for-loops
            for (int i = 0; i < presetMatrix.length; i++) { // Row
                for (int j = 0; j < presetMatrix[i].length; j++) { // Column
                    System.out.print(presetMatrix[i][j] + " ");
                }
                System.out.println();
            }

            // Enhanced for-each loops
            for (int[] row : presetMatrix) {
                for (int num : row) {
                    System.out.print(num + " ");
                }
                System.out.println();
            }

            // 5. Useful Properties
            /*
             * presetMatrix.length -> Number of rows
             * presetMatrix[i].length -> Number of columns in row i
             */

            System.out.println("Rows: " + presetMatrix.length); // 3
            System.out.println("Columns (row 0): " + presetMatrix[0].length); // 3

            // 6. Printing full 2D array
            System.out.println(Arrays.deepToString(presetMatrix));

        }
    }

    // Multiply two matrices
    public static int[][] multiplyMatrices(int[][] A, int[][] B) {
        int rowsA = A.length;
        int colsA = A[0].length;
        int colsB = B[0].length;

        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return result;
    }

    // Check if two matrices are equal
    public static boolean areEqual(int[][] A, int[][] B) {
        if (A.length != B.length || A[0].length != B[0].length)
            return false;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                if (A[i][j] != B[i][j])
                    return false;
            }
        }
        return true;
    }

    public static int[][] identityMatrix(int size) {
        int[][] identity = new int[size][size];
        for (int i = 0; i < size; i++) {
            identity[i][i] = 1;
        }
        return identity;
    }

    // Print 2D array
    public static void print2DArray(int[][] arr) {
        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }

    // Fill 2D array with a value
    public static void fill2DArray(int[][] arr, int value) {
        for (int[] row : arr) {
            Arrays.fill(row, value);
        }
    }

    // Copy 2D array
    public static int[][] copy2DArray(int[][] arr) {
        int[][] copy = new int[arr.length][];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = Arrays.copyOf(arr[i], arr[i].length);
        }
        return copy;
    }

    // Transpose 2D array
    public static int[][] transpose(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        int[][] transposed = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transposed[j][i] = arr[i][j];
            }
        }
        return transposed;
    }

    // Rotate 2D array 90 degrees clockwise
    public static int[][] rotate90Clockwise(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        int[][] rotated = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                rotated[j][row - 1 - i] = arr[i][j];
            }
        }
        return rotated;
    }

    public static int[][] rotate90Counterclockwise(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        int[][] rotated = new int[col][row];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                rotated[col - 1 - j][i] = arr[i][j];
            }
        }
        return rotated;
    }

    public static int[][] rotate180(int[][] arr) {
        int row = arr.length;
        int col = arr[0].length;
        int[][] rotated = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                rotated[row - 1 - i][col - 1 - j] = arr[i][j];
            }
        }
        return rotated;
    }

    // If your array is n × n (square), you can rotate in-place without creating a new array:
    public static void rotate90ClockwiseInPlace(int[][] matrix) {
        int n = matrix.length;
        // Transpose the matrix
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        // Reverse each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n - 1 - j];
                matrix[i][n - 1 - j] = temp;
            }
        }
    }

    // Find max element
    public static int maxElement(int[][] arr) {
        int max = Integer.MIN_VALUE;
        for (int[] row : arr) {
            for (int val : row) {
                max = Math.max(max, val);
            }
        }
        return max;
    }

    // Sum all elements
    public static int sum2DArray(int[][] arr) {
        int sum = 0;
        for (int[] row : arr) {
            for (int val : row) {
                sum += val;
            }
        }
        return sum;
    }

    // Check if array is square
    public static boolean isSquare(int[][] arr) {
        int rows = arr.length;
        for (int[] row : arr) {
            if (row.length != rows)
                return false;
        }
        return true;
    }
}