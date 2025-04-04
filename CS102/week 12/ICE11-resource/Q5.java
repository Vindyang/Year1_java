
public class Q5 {
    
    public static long countVowels(String inputString) {
        return null;             
    }

    public static void main(String[] args) {
        int num = 1;

        // Test Case 1: Regular test case with mixed case
        {
            String str = "Java is SOO fun";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 6%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 2: Empty string
        {
            String str = "";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 0%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 3: String with no vowels
        {
            String str = "bcdfghjklmnpqrstvwxyz";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 0%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 4: String with all vowels
        {
            String str = "aeiouAEIOU";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 10%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 5: String with only spaces
        {
            String str = "     ";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 0%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 6: String with punctuation
        {
            String str = "Hello, World!";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 3%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 7: String with mixed letters and digits
        {
            String str = "H3ll0 W0rld!";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 0%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 8: String with only vowels
        {
            String str = "aeIou";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 5%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }

        // Test Case 9: String with uppercase vowels
        {
            String str = "AEIOU";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 5%n");
            System.out.printf("Actual  : %d%n%n", countVowels(str));
        }
    }
}
