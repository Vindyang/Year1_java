
public class Q6 {
    public static String joinWithCommas(List<String> strings) {
        return null;
    }

    public static void main(String[] args) {
        int num = 1;
        {
            List<String> strings = List.of("apple", "banana", "cherry");
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: apple,banana,cherry%n");
            System.out.printf("Actual  : %s%n%n", joinWithCommas(strings));
        }
        
        {
            List<String> strings = List.of("hello", "world");
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: hello,world%n");
            System.out.printf("Actual  : %s%n%n", joinWithCommas(strings));
        }
        
        {
            List<String> strings = List.of("Java");
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Java%n");
            System.out.printf("Actual  : %s%n%n", joinWithCommas(strings));
        }
        
        {
            List<String> strings = List.of();
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: %n");
            System.out.printf("Actual  : %s%n%n", joinWithCommas(strings));
        }
        
        {
            List<String> strings = List.of("one", "", "three");
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: one,,three%n");
            System.out.printf("Actual  : %s%n%n", joinWithCommas(strings));
        }
        
        {
            List<String> strings = List.of("123", "456", "789");
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: 123,456,789%n");
            System.out.printf("Actual  : %s%n%n", joinWithCommas(strings));
        }
    }
    }