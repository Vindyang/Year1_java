public class BubbleTeaTest {

    public static void displayHasPearlsTest(BubbleTea cup) {
        boolean hasPearls = cup.hasPearls();
        //this will print out the brand of the cup and whether it has pearls or not
        System.out.println(cup.getBrand() + " has pearls: " + hasPearls);
    }

    public static void displaySweetnessTest(BubbleTea cup) {
        boolean sweetTest = cup.isTooSweet();
        //if the sweettest is true then it will print out the brand of the cup and that it is too sweet
        if (sweetTest == true) {
            System.out.println(cup.getBrand() + " is too sweet ");
        } else {
            System.out.println(cup.getBrand() + " is low in sugar ");
        }
    }

    public static void displaySweetnessComparison(BubbleTea cup1, BubbleTea cup2) {
        boolean sweetTest = cup1.isSweeterThan(cup2);
        //if sweettest is true then it will print out the brand of cup1 is sweeter than cup2
        if (sweetTest == true) {
            System.out.println(cup1.getBrand() + " is sweeter than " + cup2.getBrand());
        } else {
            System.out.println(cup2.getBrand() + " is sweeter than " + cup1.getBrand());
        }
    }


    public static void main(String[] args) {
        // CLASSPATH
        // (A) Declare the 3 cups of bubble tea
        BubbleTea cup1 = new BubbleTea("Kong Cha", 100, true);
        BubbleTea cup2 = new BubbleTea("COIL", 80, true);
        BubbleTea cup3 = new BubbleTea("Ho Lai Ho Kee", 50, false);

        System.out.println("1. Pearl Test");
        displayHasPearlsTest(cup1);
        displayHasPearlsTest(cup2);
        displayHasPearlsTest(cup3);
        System.out.println();

        System.out.println("2. Sweetness Test");
        displaySweetnessTest(cup1);
        displaySweetnessTest(cup2);
        displaySweetnessTest(cup3);
        System.out.println();

        System.out.println("3. Sweetness Comparison Test");
        displaySweetnessComparison(cup1, cup2);
        displaySweetnessComparison(cup1, cup3);
        displaySweetnessComparison(cup2, cup3);
        System.out.println();

        cup3.increaseSugarLevel(70);
        System.out.println("3. Sweetness Comparison Test after increase in cup3 sugar level");
        displaySweetnessComparison(cup1, cup2);
        displaySweetnessComparison(cup1, cup3);
        displaySweetnessComparison(cup2, cup3);
        System.out.println();

    }
}
