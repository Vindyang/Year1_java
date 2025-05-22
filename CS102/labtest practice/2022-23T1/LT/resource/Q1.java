/**
 * Name :
 * Email:
 */
import java.util.*;

public class Q1 {

    public static long[] contains(long[] nums, long target) {

        if (nums == null) {
            return new long[0];
        }

        //creata new arraylist to store the matching number
        List<Long> matches = new ArrayList<>();

        //get the value of target by typecasting to string
        String targetStr = String.valueOf(target);

        //check if the input contains the target
        for (long num : nums) {
            if (String.valueOf(num).contains(targetStr)) {
                //add the matching target to the arraylist
                matches.add(num);
            }
        }

        //create a new long[] based on the size of the arraylist
        long[] result = new long[matches.size()];

        //get the key from the arraylist and set the result as the key
        for (int i = 0; i < matches.size(); i++) {
            result[i] = matches.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int tcNum = 1;
        {
            long[] nums = {23, 123, 231, 4123, 321, 23, 132, 2134};
            long target = 23;
            System.out.printf("Test %d:endsWith(%s, %d)%n", tcNum++, Arrays.toString(nums), target);
            System.out.printf("Expected:[23, 123, 231, 4123, 23]%n");
            long[] result = contains(nums, target);
            System.out.printf("Actual  :%s%n%n", Arrays.toString(result));
        }
        {
            long[] nums = {1234, 231, 33, 45, 3216, 123456, 10001230};
            long target = 3;
            System.out.printf("Test %d:endsWith(%s, %d)%n", tcNum++, Arrays.toString(nums), target);
            System.out.printf("Expected:[1234, 231, 33, 3216, 123456, 10001230]%n");
            long[] result = contains(nums, target);
            System.out.printf("Actual  :%s%n%n", Arrays.toString(result));
        }
        {
            long[] nums = {1234, 231, 33, 45, 3216, 123456, 10001230};
            long target = 9;
            System.out.printf("Test %d:endsWith(%s, %d)%n", tcNum++, Arrays.toString(nums), target);
            System.out.printf("Expected:[]%n");
            long[] result = contains(nums, target);
            System.out.printf("Actual  :%s%n%n", Arrays.toString(result));
        }
        {
            long[] nums = {};
            long target = 0;
            System.out.printf("Test %d:endsWith(%s, %d)%n", tcNum++, Arrays.toString(nums), target);
            System.out.printf("Expected:[]%n");
            long[] result = contains(nums, target);
            System.out.printf("Actual  :%s%n%n", Arrays.toString(result));
        }
        {
            long[] nums = null;
            long target = 0;
            System.out.printf("Test %d:endsWith(%s, %d)%n", tcNum++, Arrays.toString(nums), target);
            System.out.printf("Expected:[]%n");
            long[] result = contains(nums, target);
            System.out.printf("Actual  :%s%n%n", Arrays.toString(result));
        }
    }

}
