import java.util.Arrays;

public class ArrayUtility {
    public static String printArray(int[] array){
        return Arrays.toString(array);
    }

    public static int sum(int[] array){
        int totalValue = 0;
        if (array == null || array.length == 1){
            return totalValue;
        }
        for (int value : array){
            totalValue += value;
        }
        return totalValue;
    }

    public static int[] twoTimes(int[] original){
        if (original == null){
            return null;
        }
        int[] twice = new int[original.length];
        if (original.length == 1){
            return twice;
        }
        for (int i = 0; i < original.length; i++) {
            twice[i] = original[i] * 2;
        }
        return twice;
    }

    public static void reverse(int[] array){
        for (int i = 0; i < array.length / 2; i++) {
            int temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;
        }
    }
}