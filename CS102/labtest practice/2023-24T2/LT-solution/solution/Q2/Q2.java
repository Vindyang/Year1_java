import java.util.*;

public class Q2 {
    public static int[] getRGB(String color) {
        int red = Integer.parseInt(color.substring(1, 3), 16);
        int green = Integer.parseInt(color.substring(3, 5), 16);
        int blue = Integer.parseInt(color.substring(5), 16);
        return new int[]{red, green, blue};
    }

    private static String getHex(int color) {
        color = color;
        String result = Integer.toHexString(color);
        if (result.length() == 1) {
            result = "0" + result;
        }
        return result.toUpperCase();
    }

    private static double getStep(int start, int end, int midPoints) {
        return (end - start) / (double) (midPoints + 1);
    }

    public static List<String> blend(String color1, String color2, int midPoints) {
        int[] rgb1 = getRGB(color1);
        int[] rgb2 = getRGB(color2);
        double rStep = getStep(rgb1[0], rgb2[0], midPoints);
        double gStep = getStep(rgb1[1], rgb2[1], midPoints);
        double bStep = getStep(rgb1[2], rgb2[2], midPoints);

        List<String> result = new ArrayList<>();
        for (int i = 0; i <= midPoints + 1; i++) {
            result.add("#"
                    + getHex((int) Math.round(rgb1[0] + rStep * i))
                    + getHex((int) Math.round(rgb1[1] + gStep * i))
                    + getHex((int) Math.round(rgb1[2] + bStep * i)));
        }
        return result;
    }

    public static void main(String[] args) {
        {
            try {
                String c1 = "#000000";
                String c2 = "#FFFFFF";
                String expected = "[#000000, #171717, #2E2E2E, #464646, #5D5D5D, #747474, #8B8B8B, #A2A2A2, #B9B9B9, #D1D1D1, #E8E8E8, #FFFFFF]";
                List<String> actual = Q2.blend(c1, c2, 10);
                if (expected.equals(actual.toString())) {
                    System.out.print(",2");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        {
            try {
                String c1 = "#10EB30";
                String c2 = "#20FF40";
                String expected = "[#10EB30, #18F538, #20FF40]";
                List<String> actual = Q2.blend(c1, c2, 1);
                // System.out.println(actual);
                if (expected.equals(actual.toString())) {
                    System.out.print(",4");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        {
            try {
                String c1 = "#A0B3C5";
                String c2 = "#3355FF";
                String expected = "[#A0B3C5, #92A7CC, #859CD4, #7790DB, #6A84E2, #5C78E9, #4E6DF1, #4161F8, #3355FF]";
                List<String> actual = Q2.blend(c1, c2, 7);
                System.out.println(actual);
                if (expected.equals(actual.toString())) {
                    System.out.print(",2");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }

    }
}
