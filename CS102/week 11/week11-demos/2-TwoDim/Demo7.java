/*
 * 1. Be able to declare a 2D array
 * 2. Use the [][] notation to retrieve or set the value at a 
 *    particular slot in a 2D array
 * 3. Be able to visualize a 2D array either as a table, or an 
 *    array of arrays.
 * 4. Be able to use the length attribute to figure out the number 
 *    of rows and columns
 */
public class Demo7 {
    public static void main(String[] args) {
        int[][] arr = new int[3][2];

        int[][] arr2 = new int[3][1];
        arr2[0] = new int[2];
        arr2[1] = new int[2];
        arr2[2] = new int[2];


        System.out.println(arr.length);
        System.out.println(arr[0].length);
        System.out.println(arr[1].length);
        System.out.println(arr[2].length);
    }
}
