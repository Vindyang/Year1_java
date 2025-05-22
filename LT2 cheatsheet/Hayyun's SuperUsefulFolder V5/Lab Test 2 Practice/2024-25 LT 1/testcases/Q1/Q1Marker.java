import java.io.*;

public class Q1Marker {

    private static int totalMark = 0;
    private static PrintStream writer;

    public static void main(String[] args) 
    throws IOException {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();

        // Write total mark for this question
        String outputFilename = "../q1mark.txt";
        boolean append = false;
        writer = new PrintStream(new FileOutputStream(outputFilename, append));
        System.out.println(totalMark);
        writer.println(totalMark);
        writer.close();
    }

    // Standard test: hour, min and sec of t1 all less than t2
    public static void test1() {
        try {
            String t1 = "03:35:02";
            String t2 = "07:47:56";
            String result = Q1.timeDiff(t1, t2);
            int mark = 0;

            if (result.equals("04:12:54")) {
                mark = 4;
            } else {
                System.out.println("test1 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("test1 failed:");
            e.printStackTrace();
        }
    }

    // Swapping t1 and t2 of standard test
    public static void test2() {
        try {
            String t1 = "07:47:56";
            String t2 = "03:35:02";
            String result = Q1.timeDiff(t1, t2);
            int mark = 0;

            if (result.equals("04:12:54")) {
                mark = 2;
            } else {
                System.out.println("test2 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("test2 failed:");
            e.printStackTrace();
        }
    }

    // Sec of t1 not less than sec of t2
    public static void test3() {
        try {
            String t1 = "21:39:21";
            String t2 = "22:47:15";
            String result = Q1.timeDiff(t1, t2);     
    
            int mark = 0;
            if (result.equals("01:07:54")) {
                mark = 2;
            } else {
                System.out.println("test3 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("test3 failed:");
            e.printStackTrace();
        }
    }

    // Min of t1 not less than min of t2
    public static void test4() {
        try {
            String t1 = "06:49:15";
            String t2 = "21:47:21";
            String result = Q1.timeDiff(t1, t2);
                
            int mark = 0;
            if (result.equals("14:58:06")) {
                mark = 2;
            } else {
                System.out.println("test4 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("test4 failed:");
            e.printStackTrace();
        }
    }

    // Hour of t1 not less than hour of t2
    public static void test5() {
        try {
            String t1 = "21:47:15";
            String t2 = "06:49:31";
            String result = Q1.timeDiff(t1, t2);
                
            int mark = 0;
            if (result.equals("14:57:44")) {
                mark = 2;
            } else {
                System.out.println("test5 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("test5 failed:");
            e.printStackTrace();
        }
    }

    // Sec and min of t1 not less than sec and min of t2
    public static void test6() {
        try {
            String t1 = "20:47:21";
            String t2 = "22:39:15";
            String result = Q1.timeDiff(t1, t2);
                
            int mark = 0;
            if (result.equals("01:51:54")) {
                mark = 2;
            } else {
                System.out.println("test6 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("test6 failed:");
            e.printStackTrace();
        }
    }

    // t1 equal to t2
    public static void test7() {
        try {
            String t1 = "23:57:12";
            String t2 = "23:57:12";
            String result = Q1.timeDiff(t1, t2);
                
            int mark = 0;
            if (result.equals("00:00:00")) {
                mark = 2;
            } else {
                System.out.println("test7 failed: " + result);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("test7 failed:");
            e.printStackTrace();
        }
    }    
}
