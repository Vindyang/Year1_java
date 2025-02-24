/*
 * Name    :
 * Email ID:
*/
public class Q1 {
    public static String convert(String time12) {
        // ..
        return null;
    }

    public static void main(String[] args) {
        int tcNum = 1;
        {
            try {
                String input = "02:02:02PM";
                System.out.printf("Test %d  :convert(\"%s\")%n", tcNum++, input);
                String expected = "14:02:02";
                String actual = convert(input);
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Fail");
            }
            System.out.println();
        }
        {
            try {
                String input = "02:02:02AM";
                System.out.printf("Test %d  :convert(\"%s\")%n", tcNum++, input);
                String expected = "02:02:02";
                String actual = convert(input);
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Fail");
            }
            System.out.println();
        }
        {
            try {
                String input = "12:02:01AM";
                System.out.printf("Test %d  :convert(\"%s\")%n", tcNum++, input);
                String expected = "00:02:01";
                String actual = convert(input);
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Fail");
            }
            System.out.println();
        }
        {
            try {
                String input = "12:02:01PM";
                System.out.printf("Test %d  :convert(\"%s\")%n", tcNum++, input);
                String expected = "12:02:01";
                String actual = convert(input);
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Fail");
            }
            System.out.println();
        }
    }
}
