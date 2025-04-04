import java.util.*;

public class Q1 {
    public static int[] minusOne(int[] inputArray) {
        return Arrays.stream(inputArray)
                     .map(x -> x - 1)
                     .toArray();
    }

    public static void main(String[] args) {
        int num = 1;

        // Test Case 1: Regular test case
        {
            int[] arr = { 2, -1, 4, 16 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[1, -2, 3, 15]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(minusOne(arr)));
        }

        // Test Case 2: Empty array
        {
            int[] arr = {};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(minusOne(arr)));
        }

        // Test Case 3: Single-element array (positive)
        {
            int[] arr = { 5 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[4]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(minusOne(arr)));
        }

        // Test Case 4: Single-element array (negative)
        {
            int[] arr = { -3 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[-4]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(minusOne(arr)));
        }

        // Test Case 5: Array with all zeros
        {
            int[] arr = { 0, 0, 0, 0 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[-1, -1, -1, -1]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(minusOne(arr)));
        }

        // Test Case 6: Large positive and negative values (edge case)
        {
            int[] arr = { Integer.MAX_VALUE, Integer.MIN_VALUE };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[%d, %d]%n", Integer.MAX_VALUE - 1, Integer.MIN_VALUE - 1);
            System.out.printf("Actual  :%s%n%n", Arrays.toString(minusOne(arr)));
        }

        // Test Case 7: Alternating positive and negative numbers
        {
            int[] arr = { -10, 15, -20, 25 };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[-11, 14, -21, 24]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(minusOne(arr)));
        }
    }

    
}
