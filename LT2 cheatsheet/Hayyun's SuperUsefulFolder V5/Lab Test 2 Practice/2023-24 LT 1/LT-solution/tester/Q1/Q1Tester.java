
public class Q1Tester {


    public static void main(String[] args) {
        int score = 0;
        {
            try {
                String input = "01:59:12PM";
                String expected = "13:59:12";
                System.out.print("TC1  :");
                String actual = Q1.convert(input);
                if (expected.equals(actual)) {
                    System.out.print("4/4");
                    score += 4;
                } else {
                    System.out.print("0/4");
                }
            } catch (Throwable e) {
                System.out.print("0/4");
            }
            System.out.println();
        }
        {
            try {
                String input = "01:59:12AM";
                String expected = "01:59:12";
                String actual = Q1.convert(input);
                System.out.print("TC2  :");
                if (expected.equals(actual)) {
                    System.out.print("4/4");
                    score += 4;
                } else {
                    System.out.print("0/4");
                }
            } catch (Throwable e) {
                System.out.print("0/4");
            }
            System.out.println();
        }
        {
            try {
                String input = "12:12:12AM";
                String expected = "00:12:12";
                String actual = Q1.convert(input);
                System.out.print("TC3  :");
                if (expected.equals(actual)) {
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
                String input = "12:12:12PM";
                String expected = "12:12:12";
                String actual = Q1.convert(input);
                System.out.print("TC4  :");
                if (expected.equals(actual)) {
                    System.out.print("3/3");
                    score += 3;
                } else {
                    System.out.print("0/3");
                }
            } catch (Throwable e) {
                System.out.print("0/3");
            }
        }
        System.out.println();
        System.out.println("total:" + score);
    }
}
