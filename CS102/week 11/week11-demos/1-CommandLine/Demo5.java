/*
 * 
 * 1. Understand what is (String[] args) in the main method’s signature.
 * 2. Be able to use this String array in any way.
 * 3. Be able to pass a series of values to the main method as a 
 *    String array when running the program from command line.
 */
public class Demo5 {
    //only 1 variable legth parameter in a method
    // the variable length parameter must be the last
    public static void doX(String... arr) {
        for (String value : arr) {
            System.out.println(value);
        }
    }

    public static void doY(String[] arr) {
        for (String value : arr) {
            System.out.println(value);
        }
    }


    // public static void main(String[] args) {
        public static void main(String... args) {
        doX("apple");
        doX("apple", "orange");
        doX(new String[]{"apple", "orange"});

        //doY("apple");
        //doY("apple", "orange");
        doY(new String[]{"apple", "orange"});
    }
}
