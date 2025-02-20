/*
 * ArrayIndexOutOfBoundsException
 * Thrown when code uses an illegal index to access an array
 */
public class Demo2 {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3 };
        System.out.println(arr[-1]); // -1 is not a valid index
    }
}
