import java.util.*;

/*
 * 1. Copying an array
 * 2. Shallow copy vs deep copy
 */
public class Demo3 {
    public static void main(String[] args) {
        // copy an array - method 1
        {
            int[] arr = { 3, 9, 5, 7, 3, 1, 2 };
            int[] copy = new int[arr.length];
            for(int i = 0; i < arr.length; i++) {
                copy[i] = arr[i];
            }
            System.out.println(Arrays.toString(copy));
        }
        // copy an array - method 2
        {
            int[] arr = { 3, 9, 5, 7, 3, 1, 2 };
            int[] copy = Arrays.copyOf(arr, arr.length);

            int[] result = Arrays.copyOfRange(arr, 2, 5);

            System.out.println(Arrays.toString(copy));
            System.out.println(Arrays.toString(result));
        }
        {
            int[] arr = { 3, 9, 5, 7, 3, 1, 2};
            int[] copy = new int[arr.length];
            //source, srcIdx, dest, destIdx, numberOfElementsToCopy
            System.arraycopy(arr, 2, copy, 0, arr.length - 2);
            System.out.println(Arrays.toString(copy));
        }
        {
            Person[] arr = {new Person(11, "lian"), new Person(13, "beng")};
            Person[] copy = Arrays.copyOf(arr, arr.length);
            arr[0].setAge(100);
            System.out.println(Arrays.toString(arr));
            System.out.println(Arrays.toString(copy));
        }
    }
}
