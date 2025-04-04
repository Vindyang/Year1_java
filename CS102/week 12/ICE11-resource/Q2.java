import java.util.*;
public class Q2 {

    public static long[] doubleTheValue(int[] input) {
        return Arrays.stream(input)
                     .asLongStream()
                     .map(x -> x * 2L)
                     .toArray();
    }

    public static void main(String[] args) {
        int num = 1;
        // Test Case 1: Regular test case
        {
            int[] arr = { 2, -1, 4, 16 };
            System.out.printf("Test %d%n", num);
            System.out.printf("Expected:[4, -2, 8, 32]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(doubleTheValue(arr)));
        }
        // Test Case 2: Empty array
        {
            int[] arr = {};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(doubleTheValue(arr)));
        }
        // Test Case 3: Single-element array (positive)
        {
            int[] arr = { 5 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[10]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(doubleTheValue(arr)));
        }

        // Test Case 4: Single-element array (negative)
        {
            int[] arr = { -3 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[-6]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(doubleTheValue(arr)));
        }

        // Test Case 5: Array with all zeros
        {
            int[] arr = { 0, 0, 0, 0 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[0, 0, 0, 0]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(doubleTheValue(arr)));
        }

        // Test Case 6: Large positive and negative values
        {
            int[] arr = { Integer.MAX_VALUE, Integer.MIN_VALUE };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[%d, %d]%n", Integer.MAX_VALUE * 2L, Integer.MIN_VALUE * 2L);
            System.out.printf("Actual  :%s%n%n", Arrays.toString(doubleTheValue(arr)));
        }

        // Test Case 7: Alternating positive and negative numbers
        {
            int[] arr = { -10, 15, -20, 25 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[-20, 30, -40, 50]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(doubleTheValue(arr)));
        }
    }
}