import java.util.*;

public class Q3 {

    public static int sumOfPositiveValues(int[] inputArray) {
        return Arrays.stream(inputArray)
                     .filter(x -> x > 0)
                     .reduce(0, (a,b) -> a + b);
                     //.sum();
    }

    public static void main(String[] args) {
        int num = 1;

        // Test Case 1: Regular test case
        {
            int[] arr = {-1, 2, -4, 6, -9};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 8%n");
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 2: Empty array
        {
            int[] arr = {};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 0%n");
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 3: Array with no positive values
        {
            int[] arr = {-1, -2, -3, -4};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 0%n");
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 4: Array with only one positive value
        {
            int[] arr = {5};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 5%n");
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 5: Array with one positive and one negative value
        {
            int[] arr = {5, -3};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 5%n");
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 6: Array with large positive and negative values
        {
            int[] arr = {Integer.MAX_VALUE, -Integer.MAX_VALUE, 100, -100};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: %d%n", Integer.MAX_VALUE + 100);
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 7: Array with alternating positive and negative numbers
        {
            int[] arr = {-10, 15, -20, 25};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 40%n"); // 15 + 25 = 40
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 8: Array with all zeros
        {
            int[] arr = {0, 0, 0};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 0%n");
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }

        // Test Case 9: Array with both large and small numbers
        {
            int[] arr = {1, -1, 10, -10, 50, -50};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 61%n"); // 1 + 10 + 50 = 61
            System.out.printf("Actual  : %d%n%n", sumOfPositiveValues(arr));
        }
    }
}