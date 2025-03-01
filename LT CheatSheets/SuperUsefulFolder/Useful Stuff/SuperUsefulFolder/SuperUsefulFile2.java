import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class SuperUsefulFile2 {
    
    // Generic Container Class
    static class Container<T> {
        private T instance;

        public Container(T instance) {
            this.instance = instance;
        }

        @Override
        public String toString() {
            return instance.toString();
        }
    }

    // Bubble Sort Methods
    public static void bubbleSortIntAsc(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void bubbleSortIntDesc(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void bubbleSortStringAsc(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void bubbleSortStringDesc(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) < 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Additional Utility Methods
    public static String alternateUppercase(String s) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(s.charAt(i)));
            } else {
                result.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        return result.toString();
    }

    // Main Method to Test Functions
    public static void main(String[] args) {
        // Integer and String Conversions
        System.out.println(Integer.parseInt("42"));
        System.out.println(Integer.parseInt("AA", 16));
        System.out.println(Integer.toHexString(255));
        System.out.println(Integer.toBinaryString(5));
        System.out.println(Integer.toOctalString(8));
        System.out.println(Integer.bitCount(15));
        System.out.println(Integer.valueOf("42"));

        // Math Functions
        System.out.println(Math.abs(-5));
        System.out.println(Math.max(10, 20));
        System.out.println(Math.min(10, 20));
        System.out.println(Math.pow(2, 3));
        System.out.println(Math.sqrt(16));
        System.out.println(Math.random());
        System.out.println(Math.round(1.26786));

        // String Functions
        System.out.println("Hello".toLowerCase());
        System.out.println("Hello".toUpperCase());
        System.out.println("Hello".charAt(1));
        System.out.println("Hello".length());
        System.out.println("Hello World".substring(0, 5));
        System.out.println(Arrays.toString("Hello World".split(" ")));
        System.out.println("Hello".replace('l', 'x'));
        System.out.println("Hello".indexOf('e'));
        System.out.println("Hello".contains("ll"));
        System.out.println("Hello".startsWith("He"));
        System.out.println("Hello".endsWith("o"));
        System.out.println("  Hello  ".trim());
        System.out.println(String.join(", ", "One", "Two", "Three"));
        System.out.println("123".matches("\\d+"));
        
        // Date & Time
        System.out.println(LocalDate.now());
        System.out.println(LocalTime.now());
        System.out.println(LocalDateTime.now());
        System.out.println(DateTimeFormatter.ofPattern("yyyy-MM-dd").format(LocalDate.now()));
        
        // Character Functions
        System.out.println(Character.isLetter('a'));
        System.out.println(Character.isDigit('9'));
        System.out.println(Character.isLetterOrDigit('A'));
        System.out.println(Character.toUpperCase('a'));
        System.out.println(Character.toLowerCase('A'));
        System.out.println(Character.isWhitespace(' '));
        System.out.println(Character.isUpperCase('A'));
        System.out.println(Character.isLowerCase('a'));
        System.out.println(Character.getNumericValue('9'));
        
        // Array Functions
        int[] arr = {3, 1, 4, 1, 5};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.binarySearch(arr, 4));
        System.out.println(Arrays.equals(new int[]{1, 2, 3}, new int[]{1, 2, 3}));
        
        // Collections Functions
        List<Integer> list = Arrays.asList(1, 2, 3);
        Collections.sort(list);
        System.out.println(list);
        Collections.reverse(list);
        System.out.println(list);
        Collections.shuffle(list);
        System.out.println(list);
    }
}
