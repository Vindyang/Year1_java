/*
 * Name    :
 * Email ID:
*/
public class Q5 {
    public static String multiply(String poly1, String poly2) {
        return null;
    }
    
    public static void main(String[] args) {
        int tcNum = 1;
        {
            try {
                String poly1 = "3x^3+4 x - 1";
                String poly2= "5x^3 - 4 x^2 + 2x +3";
                System.out.printf("TC%d: multiply(\"%s\", \"%s\")%n", tcNum++, poly1, poly2);
                String expected = "15x^6 - 12x^5 + 26x^4 - 12x^3 + 12x^2 + 10x - 3";
                String actual = "" + multiply(poly1, poly2);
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
                String poly1 = "4x^2 - 3";
                String poly2= "3x^3 + 4x - 1"; 
                System.out.printf("TC%d: multiply(\"%s\", \"%s\")%n", tcNum++, poly1, poly2);
                String expected = "12x^5 + 7x^3 - 4x^2 - 12x + 3";
                String actual = "" + multiply(poly1, poly2);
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
                String poly1 = "4 x^10 - 3";
                String poly2= "2x + 3x - 1"; 
                System.out.printf("TC%d: multiply(\"%s\", \"%s\")%n", tcNum++, poly1, poly2);
                String expected = "20x^11 - 4x^10 - 15x + 3";
                String actual = "" + multiply(poly1, poly2);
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
