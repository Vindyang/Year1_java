/*
 * Name    :
 * Email ID:
*/
public class Q1 {
    public static String convert(String time12) {
        String result = time12.substring(2, time12.length() - 2);
        int front = Integer.parseInt(time12.substring(0, 2));

        boolean AM = time12.substring(time12.length() - 2, time12.length()).equals("AM") ? true : false;

        if (AM && front == 12) {
            front -= 12;
        } else if (!AM && front < 12) {
            front += 12;
        }

        String frontStr = "";
        if (front <= 9) {
            frontStr = "0" + String.valueOf(front);
        } else {
            frontStr = String.valueOf(front);
        }

        return frontStr + result;
    }

    public static void main(String[] args) {
        int tcNum = 1;
        {
            try {
                String input = "02:02:02PM";
                System.out.printf("Test %d :convert(\"%s\")%n", tcNum++, input);
                String expected = "14:02:02";
                String actual = convert(input);
                System.out.println("Expected:" + expected);
                System.out.println("Actual :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result :Passed");
                } else {
                    System.out.println("Result :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Fail");
            }
            System.out.println();
        }
        {
            try {
                String input = "02:02:02AM";
                System.out.printf("Test %d :convert(\"%s\")%n", tcNum++, input);
                String expected = "02:02:02";
                String actual = convert(input);
                System.out.println("Expected:" + expected);
                System.out.println("Actual :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result :Passed");
                } else {
                    System.out.println("Result :Failed");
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
