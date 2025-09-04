import java.util.*;

public class NumbersArray {
    public static void main(String[] args) {
        Integer[] input = {1,2,3,4,1,5};

        System.out.println("Input : " + Arrays.toString(input));
        System.out.println("Max number : " + findMax(input));
        System.out.println("Duplicate numbers : " + Arrays.toString(findDuplicates(input)));
        System.out.println("Unique numbers : " + Arrays.toString(findUnique(input)));       
        
        System.out.println();

        input = new Integer[] {1,2,3,4,1,2,5,3};

        System.out.println("Input : " + Arrays.toString(input));
        System.out.println("Max number : " + findMax(input));
        System.out.println("Duplicate numbers : " + Arrays.toString(findDuplicates(input)));
        System.out.println("Unique numbers : " + Arrays.toString(findUnique(input))); 
    }

    // Write your methods here
    // 1. Write a method named findMax that returns the maximum value in the array
    public static int findMax(Integer[] arr) {
        // check if array is empty or null
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array is null or empty");
        }
        // set the first element in the array as the maximum value
        int max = arr[0];
        // iterate through the array
        for (int i = 1; i < arr.length; i++) {
            // if the current element is greater than the maximum value, set the maximum value to the current element
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 2. Write a method named findDuplicates that returns an array containing the duplicate values in the array
    public static Integer[] findDuplicates(Integer[] arr) {
        // set integer of duplicates
        Set<Integer> duplicates = new HashSet<>();
        // set integer of number that have appeared
        Set<Integer> appeared = new HashSet<>();

        for (Integer num : arr) {
            if (appeared.contains(num)) {
                duplicates.add(num);
            } else {
                appeared.add(num);
            }
        }

        return duplicates.toArray(new Integer[0]);
    }

    // 3. Write a method named findUnique that returns an array containing the unique values in the array
    public static Integer[] findUnique(Integer[] arr) {
        // map to store the count of each number
        Map<Integer, Integer> countNum = new HashMap<>();
        // iterate each number in the array
        for (Integer num : arr) {
            // count the occurrence of each number or set to 1 if it is the first time
            countNum.put(num, countNum.getOrDefault(num, 0) + 1);
        }
        // store the unique number in a list
        List<Integer> uniqueList = new ArrayList<>();
        // iterate through the map to find the unique number
        for (Map.Entry<Integer, Integer> entry : countNum.entrySet()) {
            // if the count is 1, it is a unique number
            if (entry.getValue() == 1) {
                // add the unique number to the list by getting the key from the map entry
                uniqueList.add(entry.getKey());
            }
        }

        return uniqueList.toArray(new Integer[0]);
    }
}