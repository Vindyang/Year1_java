import java.util.*;

public class NumberUtils {
    public static  int max(int... arr) {
        if (arr == null || arr.length == 0 ) {
            throw new IllegalArgumentException();
        }

        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int[] createArray(Map<Integer, Integer> map) {
        int size = 0;
        if (map == null) {
            throw new IllegalArgumentException();
        }

        for (int value : map.values()) {
            size += value;
        }
    
    int[] result = new int[size];
    int idx = 0;
    for (int key : map.keySet()) {
        int count = map.get(key);

        for (int i = 0; i < count; i++) {
            result[idx++] = key;
        }
    }
    return result;
}

    public static Map<Integer, Integer> calculateFrequency(int[] arr) {
    if (arr == null) {
        throw new IllegalArgumentException();
    }

    Map<Integer, Integer> result = new HashMap<>();

      for (int i = 0; i < arr.length; i++) {
        Integer count = result.get(arr[i]);
        if (count == null) {
            count = 0;
        }
        result.put(arr[i], count + 1);
      }
      return result;
    }

    public static List<Pair> findPairs(int[] arr, int value) throws Throwable {
        List<Pair> uniquePairs = new ArrayList<>();
        if (arr == null) {
            return uniquePairs;
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == value) {
                    uniquePairs.add(new Pair(arr[i], arr[j]));
                }
            }
        }
        return uniquePairs;
    }

    public static int findTheMissingNumber(int[] arr, int n) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (arr.length == 0) {
            return n;
        }

        int expectedTotal = n * (n + 1) / 2;
        int total = 0;
        for (int value : arr) {
            total += value;
        }
        int missingNumbers = expectedTotal - total;
        return missingNumbers;
    }
}
