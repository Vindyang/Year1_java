public class Q1 {
    public static String convert(String time12hrFormat) {
        boolean isMorn = time12hrFormat.endsWith("AM");

        // remove the trailing AM/PM
        time12hrFormat = time12hrFormat.substring(0, time12hrFormat.length() - 2);

        // extract it into the hours component and the rest
        String hours = time12hrFormat.substring(0, 2);
        String minutesAndSeconds = time12hrFormat.substring(3);

        boolean is12hr = hours.equals("12");
        if (isMorn && is12hr) {          // midnight
            hours = "00";
        } else if (!isMorn && !is12hr) { // after 12nn
            hours = Integer.parseInt(hours) + 12 + "";
        }
        return hours + ":" + minutesAndSeconds;
    }

    public static void main(String[] args) {
        {
            try {
                String input = "01:59:12PM";
                String expected = "13:59:12";
                String actual = Q1.convert(input);
                if (expected.equals(actual)) {
                    System.out.print(",3");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        {
            try {
                String input = "01:59:12AM";
                String expected = "01:59:12";
                String actual = Q1.convert(input);
                if (expected.equals(actual)) {
                    System.out.print(",3");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        {
            try {
                String input = "12:12:12AM";
                String expected = "00:12:12";
                String actual = Q1.convert(input);
                if (expected.equals(actual)) {
                    System.out.print(",3");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        {
            try {
                String input = "12:12:12PM";
                String expected = "12:12:12";
                String actual = Q1.convert(input);
                if (expected.equals(actual)) {
                    System.out.print(",3");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
    }
}
