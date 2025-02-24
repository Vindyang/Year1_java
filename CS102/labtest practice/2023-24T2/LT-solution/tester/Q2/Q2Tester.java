import java.util.*;

public class Q2Tester {
    public static void main(String[] args) {
        int score = 0;
        {
            try {
                String c1 = "#000000";
                String c2 = "#FFFFFF";
                String expected ="[#000000, #171717, #2E2E2E, #464646, #5D5D5D, #747474, #8B8B8B, #A2A2A2, #B9B9B9, #D1D1D1, #E8E8E8, #FFFFFF]";
                List<String> actual = Q2.blend(c1, c2, 10);
                System.out.print("TC1  :");
                if (expected.equals(actual.toString())) {
                    score += 1;
                    System.out.print("1/1");
                } else {
                    System.out.print("0/1");
                }
            } catch (Throwable e) {
                System.out.print("0/1");
            }
            System.out.println();
        }
        {
            try {
                String c1 = "#000000";
                String c2 = "#F0F0F0";
                String expected ="[#000000, #222222, #454545, #676767, #898989, #ABABAB, #CECECE, #F0F0F0]";
                List<String> actual = Q2.blend(c1, c2, 6);
                System.out.print("TC2  :");
                if (expected.equals(actual.toString())) {
                    score += 1;
                    System.out.print("1/1");
                } else {
                    System.out.print("0/1");
                }
            } catch (Throwable e) {
                System.out.print("0/1");
            }
            System.out.println();
        }
        {
            try {
                String c1 = "#10EB30";
                String c2 = "#20FF40";
                String expected = "[#10EB30, #18F538, #20FF40]";
                List<String> actual = Q2.blend(c1, c2, 1);
                System.out.print("TC3  :");
                if (expected.equals(actual.toString())) {
                    score += 5;
                    System.out.print("5/5");
                } else {
                    System.out.print("0/5");
                }
            } catch (Throwable e) {
                System.out.print("0/5");
            }
            System.out.println();
        }
        {
            try {
                String c1 = "#A0B3C5";
                String c2 = "#3355FF";
                String expected = "[#A0B3C5, #92A7CC, #859CD4, #7790DB, #6A84E2, #5C78E9, #4E6DF1, #4161F8, #3355FF]";
                List<String> actual = Q2.blend(c1, c2, 7);
                System.out.print("TC4  :");
                if (expected.equals(actual.toString())) {
                    score += 1;
                    System.out.print("1/1");
                } else {
                    System.out.print("0/1");
                }
            } catch (Throwable e) {
                System.out.print("0/1");
            }
            System.out.println();
        }
        System.out.println("Total:" + score + "/8");
    }
}
