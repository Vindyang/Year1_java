
/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class Q2 {
    public static List<String> blend(String color1, String color2, int midPoints) {
        List<String> result = new ArrayList<>();
        result.add(color1);
        for (int i = 0; i < midPoints; i++) {
            result.add("#");
        }
        result.add(color2);

        for (int i = 0; i < 3; i++) {
            int idx1 = i * 2 + 1;
            int idx2 = i * 2 + 3;
            double rStart = Integer.parseInt(color1.substring(idx1, idx2), 16);
            double difference = Integer.parseInt(color2.substring(idx1, idx2), 16)
                    - Integer.parseInt(color1.substring(idx1, idx2), 16);
            double interval = difference / (midPoints + 1);
            loopy(rStart, interval, result, midPoints);
            // System.out.println("-------------------");
        }

        return result;
    }

    public static void loopy(double start, double interval, List<String> result, int midPoints) {

        for (int i = 0; i < midPoints; i++) {
            String hex = Integer.toHexString((int) Math.round(start + interval)).toUpperCase();

            if (hex.length() == 1) {
                hex = "0" + hex;
            }
            result.set(i + 1, result.get(i + 1) + hex);
            start += interval;
        }
    }

    public static void main(String[] args) {
        int tcNum = 1;
        {
            try {
                String c1 = "#6496FF";
                String c2 = "#0AD2E1";
                int midPoints = 2;
                System.out.printf("TC%d: blend(\"%s\", \"%s\", %d)%n", tcNum++, c1, c2, midPoints);
                String expected = "[#6496FF, #46AAF5, #28BEEB, #0AD2E1]";
                String actual = "" + blend(c1, c2, midPoints);
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Result  :Failed");
            }
            System.out.println();
        }
        {
            try {
                String c1 = "#A1B1C1";
                String c2 = "#0011EE";
                int midPoints = 3;
                System.out.printf("TC%d: blend(\"%s\", \"%s\", %d)%n", tcNum++, c1, c2,
                        midPoints);
                String expected = "[#A1B1C1, #7989CC, #5161D8, #2839E3, #0011EE]";
                String actual = "" + blend(c1, c2, midPoints);
                System.out.println("Expected:" + expected);
                System.out.println("Actual :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result :Passed");
                } else {
                    System.out.println("Result :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Result :Failed");
            }
            System.out.println();
        }
        {
            try {
                String c1 = "#001122";
                String c2 = "#F5FFAA";
                int midPoints = 10;
                System.out.printf("TC%d: blend(\"%s\", \"%s\", %d)%n", tcNum++, c1, c2,
                        midPoints);
                String expected = "[#001122, #16272E, #2D3C3B, #435247, #596853, #6F7D60, #86936C, #9CA879, #B2BE85, #C8D491, #DFE99E, #F5FFAA]";
                String actual = "" + blend(c1, c2, midPoints);
                System.out.println("Expected:" + expected);
                System.out.println("Actual :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result :Passed");
                } else {
                    System.out.println("Result :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Result :Failed");
            }
            System.out.println();
        }
        {
            try {
                String c1 = "#99FF96";
                String c2 = "#99FF99";
                int midPoints = 2;
                System.out.printf("TC%d: blend(\"%s\", \"%s\", %d)%n", tcNum++, c1, c2,
                        midPoints);
                String expected = "[#99FF96, #99FF97, #99FF98, #99FF99]";
                String actual = "" + blend(c1, c2, midPoints);
                System.out.println("Expected:" + expected);
                System.out.println("Actual :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result :Passed");
                } else {
                    System.out.println("Result :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Result :Failed");
            }
            System.out.println();
        }
    }
}
