/*
 * Name    :
 * Email ID:
*/
public class Q1 {
    public static String convert(String time12) {
        boolean isMorning = time12.endsWith("AM");

        int hours = Integer.parseInt(time12.substring(0, 2));

        if (isMorning && hours == 12) {
            return "00" + time12.substring(2, 8);
        } else if (!isMorning && hours < 12) {
            return (hours + 12) + time12.substring(2, 8);
        } else if (!isMorning && hours > 12) {
            return ("0" + (hours - 12)) + time12.substring(2, 8);
        } 
        else {
            return time12.substring(0, 8);
        }
    }

    /*
     * condiitons:
     * AM & 12 -> 00
     * AM & !12 -> same
     * PM &> 12 -> -12 
     */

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
                String input = "19:02:01PM";
                System.out.printf("Test %d  :convert(\"%s\")%n", tcNum++, input);
                String expected = "07:02:01";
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
