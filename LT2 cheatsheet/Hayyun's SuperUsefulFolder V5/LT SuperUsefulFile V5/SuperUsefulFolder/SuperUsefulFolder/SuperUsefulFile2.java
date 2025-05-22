import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class SuperUsefulFile2 {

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

        // 1. Match Full String

        String s = "Hello123";

        System.out.println(s.matches("[A-Za-z0-9]+")); // Only letters and digits -> true
        System.out.println(s.matches("[A-Za-z]+"));    // Only letters -> false
        System.out.println(s.matches("[0-9]+"));       // Only digits -> false
        System.out.println(s.matches("[A-Z]+"));       // Only uppercase letters -> false
        System.out.println(s.matches("[a-z]+"));       // Only lowercase letters -> false
        System.out.println(s.matches("\\s+"));         // Only whitespace -> false

        // 2. Match Specific Patterns

        String digits = "12345";
        String letters = "Hello";
        String whitespace = "    ";
        String mixed = "abc123";

        System.out.println(digits.matches("[0-9]+"));    // Only digits -> true
        System.out.println(letters.matches("[A-Za-z]+")); // Only letters -> true
        System.out.println(whitespace.matches("\\s+"));   // Only whitespace -> true
        System.out.println(mixed.matches("[a-z0-9]+"));   // Only lowercase letters and digits -> true
        System.out.println(mixed.matches("[A-Za-z0-9]+")); // true

        // 3. Useful Pattern Cheatsheet
        /*
         [A-Za-z]      -> Any letter (uppercase or lowercase)
         [0-9]         -> Any digit
         \\s           -> Any whitespace character (space, tab, etc.)
         [A-Z]         -> Uppercase letters only
         [a-z]         -> Lowercase letters only
         .             -> Any single character
         .*            -> Zero or more of any character
         .+            -> One or more of any character
         ^pattern$     -> Match entire string (start to end)
         */
    
    


        // 1. Basic Building Blocks
        /*
         [abc]    -> Match 'a', 'b', or 'c'
         [a-z]    -> Match any lowercase letter
         [A-Z]    -> Match any uppercase letter
         [0-9]    -> Match any digit
         [^abc]   -> Match any character except 'a', 'b', or 'c'
         .        -> Match any single character
         \\d      -> Match any digit (same as [0-9])
         \\D      -> Match any non-digit
         \\w      -> Match any letter, digit, or underscore [A-Za-z0-9_]
         \\W      -> Match anything except letters, digits, underscore
         \\s      -> Match whitespace (space, tab, newline)
         \\S      -> Match non-whitespace
        */

        // 2. Quantifiers (Repeat Patterns)
        /*
         X?       -> X appears 0 or 1 times (optional)
         X*       -> X appears 0 or more times
         X+       -> X appears 1 or more times
         X{n}     -> X appears exactly n times
         X{n,}    -> X appears at least n times
         X{n,m}   -> X appears between n and m times
        */

        // 3. Anchors (Start or End of String)
        /*
         ^        -> Start of string
         $        -> End of string
        */

        // 4. Grouping and Alternation
        /*
         (abc)    -> Group 'abc' together
         (a|b)    -> Match 'a' or 'b'
        */

        // 5. Example: Build Your Own Patterns
        String onlyDigits = "123456";
        System.out.println(onlyDigits.matches("\\d+")); // true

        String lettersOnly = "Hello";
        System.out.println(lettersOnly.matches("[A-Za-z]+")); // true

        String phoneNumber = "91234567";
        System.out.println(phoneNumber.matches("[89]\\d{7}")); // true (Singapore mobile number)

        String email = "test@example.com";
        System.out.println(email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")); // true (Simple email check)

        String strongPassword = "Abc123$";
        System.out.println(strongPassword.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{6,}$")); // true (Simple strong password check)

        // 6. Extra Useful Meta-Characters
        /*
         \\t      -> Tab
         \\n      -> Newline
         \\\\     -> Backslash itself
        */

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

}
