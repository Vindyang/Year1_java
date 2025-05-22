import java.util.*;

public class StatisticsHelper {

    // Method to calculate Mean
    public static double calculateMean(int[] nums) {
        double sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum / nums.length;
    }

    public static double calculateMean(ArrayList<Integer> nums) {
        double sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum / nums.size();
    }

    // Method to calculate Median
    public static double calculateMedian(int[] nums) {
        Arrays.sort(nums); // Sort the array to find the median
        int length = nums.length;
        if (length % 2 == 0) {
            // If even number of elements, median is the average of the two middle elements
            return (nums[length / 2 - 1] + nums[length / 2]) / 2.0;
        } else {
            // If odd number of elements, median is the middle element
            return nums[length / 2];
        }
    }

    public static double calculateMedian(ArrayList<Integer> nums) {
        Collections.sort(nums); // Sort the ArrayList to find the median
        int length = nums.size();
        if (length % 2 == 0) {
            // If even number of elements, median is the average of the two middle elements
            return (nums.get(length / 2 - 1) + nums.get(length / 2)) / 2.0;
        } else {
            // If odd number of elements, median is the middle element
            return nums.get(length / 2);
        }
    }

    // Method to calculate Mode
    public static List<Integer> calculateMode(int[] nums) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        int maxFrequency = Collections.max(frequencyMap.values());
        List<Integer> modes = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == maxFrequency) {
                modes.add(entry.getKey());
            }
        }
        return modes;
    }

    public static List<Integer> calculateMode(ArrayList<Integer> nums) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        int maxFrequency = Collections.max(frequencyMap.values());
        List<Integer> modes = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == maxFrequency) {
                modes.add(entry.getKey());
            }
        }
        return modes;
    }

    // Test the methods
    public static void main(String[] args) {
        // Example input
        int[] arr1 = {1, 2, 3, 3, 4};
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3, 3, 4));

        System.out.println("For Array:");
        System.out.println("Mean: " + calculateMean(arr1));
        System.out.println("Median: " + calculateMedian(arr1));
        System.out.println("Mode: " + calculateMode(arr1));

        System.out.println("\nFor ArrayList:");
        System.out.println("Mean: " + calculateMean(list1));
        System.out.println("Median: " + calculateMedian(list1));
        System.out.println("Mode: " + calculateMode(list1));
    }
}
