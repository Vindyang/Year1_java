import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Comparator;
import java.util.Collections;
import java.util.List;

/**
 * MATRIX.java
 * Contains helpful methods for working with 2D integer matrices.
 */
public class MATRIX {

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Original:");
        print2DArray(matrix);

        System.out.println("\nRotated 90 degrees:");
        print2DArray(rotate90Clockwise(matrix));

        System.out.println("\nTransposed:");
        print2DArray(transpose(matrix));

        System.out.println("\nSum: " + sum2DArray(matrix));
        System.out.println("Max: " + maxElement(matrix));
    }

    // ------------------------------
    // 🔢 MATRIX OPERATIONS
    // ------------------------------

    /**
     * Multiply two matrices A and B (A x B).
     * @param A First matrix
     * @param B Second matrix
     * @return Resultant matrix after multiplication
     */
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

    /**
     * Checks if two matrices A and B are equal (same size and values).
     * @param A First matrix
     * @param B Second matrix
     * @return true if equal, false otherwise
     */
    public static boolean areEqual(int[][] A, int[][] B) {
        if (A.length != B.length || A[0].length != B[0].length) return false;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                if (A[i][j] != B[i][j]) return false;
            }
        }
        return true;
    }

    /**
     * Creates an identity matrix of given size.
     * @param size Number of rows and columns
     * @return Identity matrix
     */
    public static int[][] identityMatrix(int size) {
        int[][] identity = new int[size][size];
        for (int i = 0; i < size; i++) {
            identity[i][i] = 1;
        }
        return identity;
    }

    // ------------------------------
    // 🛠️ MATRIX UTILITIES
    // ------------------------------

    /**
     * Prints a 2D array in row-column format.
     */
    public static void print2DArray(int[][] arr) {
        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }

    /**
     * Fills a 2D array with a given value.
     */
    public static void fill2DArray(int[][] arr, int value) {
        for (int[] row : arr) {
            Arrays.fill(row, value);
        }
    }

    /**
     * Returns a deep copy of a 2D array.
     */
    public static int[][] copy2DArray(int[][] arr) {
        int[][] copy = new int[arr.length][];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = Arrays.copyOf(arr[i], arr[i].length);
        }
        return copy;
    }

    /**
     * Transposes a 2D matrix (flips rows and columns).
     */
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

    /**
     * Rotates a 2D matrix 90 degrees clockwise.
     */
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

    /**
     * Returns the maximum element in a 2D array.
     */
    public static int maxElement(int[][] arr) {
        int max = Integer.MIN_VALUE;
        for (int[] row : arr) {
            for (int val : row) {
                max = Math.max(max, val);
            }
        }
        return max;
    }

    /**
     * Sums all elements in a 2D array.
     */
    public static int sum2DArray(int[][] arr) {
        int sum = 0;
        for (int[] row : arr) {
            for (int val : row) {
                sum += val;
            }
        }
        return sum;
    }

    /**
     * Checks if a 2D array is square (rows == columns).
     */
    public static boolean isSquare(int[][] arr) {
        int rows = arr.length;
        for (int[] row : arr) {
            if (row.length != rows) return false;
        }
        return true;
    }
}
