
public class Q4 {
    
    public static int[] removeAllOddValues(int[] inputArray) {
        return null;             
    }

    public static void main(String[] args) {
        int num = 1;

        // Test Case 1: Regular test case
        {
            int[] arr = {5, -1, 12, 10, 2, 8};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[12, 10, 2, 8]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 2: Empty array
        {
            int[] arr = {};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 3: Array with no even numbers
        {
            int[] arr = {1, 3, 5, 7};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 4: Array with all even numbers
        {
            int[] arr = {2, 4, 6, 8};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[2, 4, 6, 8]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 5: Array with a single odd number
        {
            int[] arr = {7};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 6: Array with a single even number
        {
            int[] arr = {4};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[4]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 7: Array with large positive and negative numbers
        {
            int[] arr = {Integer.MAX_VALUE, Integer.MIN_VALUE, 100, -200};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[-2147483648, 100, -200]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 8: Array with all zeros
        {
            int[] arr = {0, 0, 0, 0};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[0, 0, 0, 0]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }

        // Test Case 9: Array with alternating odd and even numbers
        {
            int[] arr = {1, 2, 3, 4, 5, 6};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected:[2, 4, 6]%n");
            System.out.printf("Actual  :%s%n%n", Arrays.toString(removeAllOddValues(arr)));
        }
    }
}
