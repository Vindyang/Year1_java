/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class Q2 {

    public static int[] getRGB(String color) {
        int red = Integer.parseInt(color.substring(1, 3), 16);
        int green = Integer.parseInt(color.substring(3, 5), 16);
        int blue = Integer.parseInt(color.substring(5), 16);
        return new int[]{red, green, blue};
    }

    public static List<String> blend(String color1, String color2, int midPoints) {
        List<String> result = new ArrayList<>();
        int[] c1 = getRGB(color1);
        int[] c2 = getRGB(color2);

        int redDiff = c2[0] - c1[0];
        int greenDiff = c2[1] - c1[1];
        int blueDiff = c2[2] - c1[2];
    
        // Calculate steps for each component
        double redStep = redDiff / (double)(midPoints + 1);
        double greenStep = greenDiff / (double)(midPoints + 1);
        double blueStep = blueDiff / (double)(midPoints + 1);
    
        for (int i = 0; i <= midPoints + 1; i++) {
            int r = (int)Math.round(c1[0] + (redStep * i));
            int g = (int)Math.round(c1[1] + (greenStep * i));
            int b = (int)Math.round(c1[2] + (blueStep * i));

            
            // Format each component with exactly 2 hex digits
            String hexColor = String.format("#%02X%02X%02X", r, g, b);
            result.add(hexColor);
        }
       
        return result;
    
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
                System.out.printf("TC%d: blend(\"%s\", \"%s\", %d)%n", tcNum++, c1, c2, midPoints);
                String expected = "[#A1B1C1, #7989CC, #5161D8, #2839E3, #0011EE]";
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
                String c1 = "#001122";
                String c2 = "#F5FFAA";
                int midPoints = 10;
                System.out.printf("TC%d: blend(\"%s\", \"%s\", %d)%n", tcNum++, c1, c2, midPoints);
                String expected = "[#001122, #16272E, #2D3C3B, #435247, #596853, #6F7D60, #86936C, #9CA879, #B2BE85, #C8D491, #DFE99E, #F5FFAA]";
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
                String c1 = "#99FF96";
                String c2 = "#99FF99";
                int midPoints = 2;
                System.out.printf("TC%d: blend(\"%s\", \"%s\", %d)%n", tcNum++, c1, c2, midPoints);
                String expected = "[#99FF96, #99FF97, #99FF98, #99FF99]";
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
    }
}
