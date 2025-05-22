/*
 * Name:
 * Email ID:
 */

import java.util.*;

public class Q1b {
    public static double percent(long[] numbers, boolean isOdd) {
        if(numbers == null || numbers.length == 0){
            return 0.0;
        }

        int counter = 0;
        int modNum = isOdd?1:0;
        for(long num : numbers){
            if(num % 2 == modNum){
                counter++;
            }
        }
        return ((float)counter / (float)numbers.length) * 100;
    }

    public static void main(String[] args) {
        int tcNum = 1;
        { // test case 1
            long[] inputs =  {6, 2};
            boolean isOdd = true;
            System.out.printf("Test %d: percent(%s, %b)%n", tcNum++, Arrays.toString(inputs),  isOdd);
            double result = percent(inputs, isOdd);
            System.out.println("Expected:0.0");
            System.out.printf("Actual  :%.1f%n", result);
            System.out.println();
        }
        { // test case 2
            long[] inputs =  {6, 2, 9, 11, 3};
            boolean isOdd = false;
            System.out.printf("Test %d: percent(%s, %b)%n", tcNum++, Arrays.toString(inputs),  isOdd);
            double result = percent(inputs, isOdd);
            System.out.println("Expected:40.0");
            System.out.printf("Actual  :%.1f%n", result);
            System.out.println();
        }
        { // test case 3
            long[] inputs =  {6, 2, 9, 11, 3, 4};
            boolean isOdd = false;
            System.out.printf("Test %d: percent(%s, %b)%n", tcNum++, Arrays.toString(inputs),  isOdd);
            double result = percent(inputs, isOdd);
            System.out.println("Expected:50.0");
            System.out.printf("Actual  :%.1f%n", result);
            System.out.println();
        }
        { // test case 4
            long[] inputs =  {6, 2, 9, 11, 3, 33};
            boolean isOdd = false;
            System.out.printf("Test %d: percent(%s, %b)%n", tcNum++, Arrays.toString(inputs),  isOdd);
            double result = percent(inputs, isOdd);
            System.out.println("Expected:33.3");
            System.out.printf("Actual  :%.1f%n", result);
            System.out.println();
        }
        { // test case 5
            long[] inputs =  {};
            boolean isOdd = false;
            System.out.printf("Test %d: percent(%s, %b)%n", tcNum++, Arrays.toString(inputs),  isOdd);
            double result = percent(inputs, isOdd);
            System.out.println("Expected:0.0");
            System.out.printf("Actual  :%.1f%n", result);
            System.out.println();
        }
        { // test case 6
            long[] inputs =  null;
            boolean isOdd = false;
            System.out.printf("Test %d: percent(%s, %b)%n", tcNum++, Arrays.toString(inputs),  isOdd);
            double result = percent(inputs, isOdd);
            System.out.println("Expected:0.0");
            System.out.printf("Actual  :%.1f%n", result);
            System.out.println();
        }
    }
}
