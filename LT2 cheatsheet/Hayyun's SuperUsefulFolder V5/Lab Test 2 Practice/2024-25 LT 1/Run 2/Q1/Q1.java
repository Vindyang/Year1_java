/*
 * Name    :
 * Email ID:
*/

import java.text.DecimalFormat;
import java.time.*;

public class Q1 {

    public static String timeDiff(String t1, String t2) {
        String result = "";
        LocalTime time = null;

        int hour1 = Integer.parseInt(t1.substring(0, 2));
        int min1 = Integer.parseInt(t1.substring(3, 5));
        int sec1 = Integer.parseInt(t1.substring(6, 8));

        int hour2 = Integer.parseInt(t2.substring(0, 2));
        int min2 = Integer.parseInt(t2.substring(3, 5));
        int sec2 = Integer.parseInt(t2.substring(6, 8));

        LocalTime time1 = LocalTime.of(hour1, min1, sec1);
        LocalTime time2 = LocalTime.of(hour2, min2, sec2);

        if (time1.isAfter(time2)) {
            time = LocalTime.of(hour1, min1, sec1);
            time = time.minusHours(hour2);
            time = time.minusMinutes(min2);
            time = time.minusSeconds(sec2);
        } else{
            time = LocalTime.of(hour2, min2, sec2);
            time = time.minusHours(hour1);
            time = time.minusMinutes(min1);
            time = time.minusSeconds(sec1);
        }

        result = time.toString();
        if(result.length() != 8)result+=":00";

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    public static void test1() {
        String t1 = "01:12:36";
        String t2 = "04:33:40";
        String result = timeDiff(t1, t2);
        System.out.println("Expected: 03:21:04");
        System.out.println("Actual:   " + result);
        System.out.println();
    }

    public static void test2() {
        String t1 = "04:33:40";
        String t2 = "01:12:36";
        String result = timeDiff(t1, t2);
        System.out.println("Expected: 03:21:04");
        System.out.println("Actual:   " + result);
        System.out.println();
    }

    public static void test3() {
        String t1 = "14:24:56";
        String t2 = "14:23:57";
        String result = timeDiff(t1, t2);
        System.out.println("Expected: 00:00:59");
        System.out.println("Actual:   " + result);
        System.out.println();
    }

    public static void test4() {
        String t1 = "00:00:01";
        String t2 = "23:59:59";
        String result = timeDiff(t1, t2);
        System.out.println("Expected: 23:59:58");
        System.out.println("Actual:   " + result);
        System.out.println();
    }

    public static void test5() {
        String t1 = "12:34:56";
        String t2 = "12:34:56";
        String result = timeDiff(t1, t2);
        System.out.println("Expected: 00:00:00");
        System.out.println("Actual:   " + result);
        System.out.println();
    }
}