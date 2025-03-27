/*
 * 1. Declare a variable of array type
 * 2. initialize an array varriable
 * 3. the length attribute
 * 4. default value
 
 */
public class Demo1 {
    public void doX() {
        int x;
        for (int i = 0; i < 5; i++) {
            // i is also a local variable
            int y; //y is a local variable
        }
    }
    public static void main(String[] args) {
        // declare an array type variable
        {
            int arr[]; //C way of doing things
            int[] arr2; //Java preferred way .. Java coding convention
            //System.out.println(arr); //local variables must be initialized before use
        }
        // initialize an array - method 1
        {
            // integral -> 0 
            // reference -> null
            // floating -> 0.0
            // char -> '\u0000'
            // booolean -> false
            int[] arr = new int[3];
            System.out.println(arr[0]); 
        }
        // initialize an array - method 2
        {
            int[] arr = {1, 3, 5};
            //arr = {2, 4, 6}; // not a valid syntax
            arr = new int[]{2, 4, 6};
            System.out.println(arr[0]);
        }
        // the length attribute
        {
            //Lsit -> .size() method
            //String -> .length() method
            //array -> length *attribute*
            int[] arr = {1, 2, 3};
            System.out.println(arr.length);
        }
        // default values
        {
            //an array of any type (primitive or reference ) is a reference data type
            int[] arr = null;
            System.out.println(arr.length);
        }
    }
}