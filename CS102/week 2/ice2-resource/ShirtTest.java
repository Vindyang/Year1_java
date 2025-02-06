public class ShirtTest {

    public static void main(String[] args) {
        //shirt objects
        Shirt shirt1 = new Shirt('R', 85.50, "SMUgger");
        Shirt shirt2 = new Shirt('B', 90.40, "SMUgger");
        Shirt shirt3 = new Shirt('G', 77.60);

        //check if shirt 1 and 2 is same brand
        boolean sameBrand1And2 = shirt1.isSameBrand(shirt2);
        System.out.println("s1 same brand as s2: " + sameBrand1And2);

        //check if shirt 2 and 3 is the same brand
        boolean sameBrand2And3 = shirt2.isSameBrand(shirt3);
        System.out.println("s2 same brand as s3: " + sameBrand2And3);

        //chnage shirt 2 colour to red
        shirt2.setColour('R');

        //orint the shirt objects to string
        System.out.println(shirt1.toString());
        System.out.println(shirt2.toString());
        System.out.println(shirt3.toString());
    }
}