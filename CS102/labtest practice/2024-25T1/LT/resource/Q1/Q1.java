/*
 * Name    :
 * Email ID:
*/

import java.text.DecimalFormat;

public class Q1 {

    public static String timeDiff(String t1, String t2) {

        // Replace the next line of code, and write your code here
        return null;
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