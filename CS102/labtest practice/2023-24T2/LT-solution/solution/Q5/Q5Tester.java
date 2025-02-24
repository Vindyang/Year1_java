public class Q5Tester {
    public static void main(String[] args) {
        int score = 0;
        {
            try {
                String poly1 = "4 x^10 - 2";
                String poly2 = "2x + 3x + 1";
                String expected = "20x^11 + 4x^10 - 10x - 2";
                String actual = Q5.multiply(poly1, poly2);
                System.out.print("TC1  :");
                if (expected.equals(actual.toString())) {
                    System.out.print("3/3");
                    score += 3;
                } else {
                    System.out.print("0/3");
                }
            } catch (Throwable e) {
                System.out.print("0/3");
            }
            System.out.println();
        }
        {
            try {
                String poly1 = "4x^2 - 3";
                String poly2 = "3x^3 + 2x - 1";
                String expected = "12x^5 - 1x^3 - 4x^2 - 6x + 3";
                String actual = Q5.multiply(poly1, poly2);
                System.out.print("TC2  :");
                if (expected.equals(actual.toString())) {
                    System.out.print("3/3");
                    score += 3;
                } else {
                    System.out.print("0/3");
                }
            } catch (Throwable e) {
                System.out.print("0/3");
            }
            System.out.println();
        }
        {
            try {
                String poly1 = "3x^3+ x - 2";
                String poly2 = "5x^3 - 4 x^2 + 2x + 3x +3";
                String expected = "15x^6 - 12x^5 + 20x^4 - 5x^3 + 13x^2 - 7x - 6";
                String actual = Q5.multiply(poly1, poly2);
                System.out.print("TC3  :");
                if (expected.equals(actual.toString())) {
                    System.out.print("2/2");
                    score += 2;
                } else {
                    System.out.print("0/2");
                }
            } catch (Throwable e) {
                System.out.print("0/2");
            }
            System.out.println();
        }
        System.out.println("Total:" + score + "/8");
    }
}
