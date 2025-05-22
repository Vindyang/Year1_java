import java.util.ArrayList;
import java.util.Arrays;

public class ConvertArraytoArrayList {

    // Convert ArrayList<Generic> to Generic[]
    public static <T> T[] arrayListToArray(ArrayList<T> list, Class<T> clazz) {
        return list.toArray((T[]) java.lang.reflect.Array.newInstance(clazz, list.size()));
    }

    // Convert Generic[] to ArrayList<Generic>
    public static <T> ArrayList<T> arrayToArrayList(T[] array) {
        return new ArrayList<>(Arrays.asList(array));
    }

    public static void main(String[] args) {
        // Example with Strings
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");

        // Convert ArrayList to array
        String[] array = arrayListToArray(list, String.class);
        System.out.println("Array: " + Arrays.toString(array));

        // Convert array back to ArrayList
        ArrayList<String> newList = arrayToArrayList(array);
        System.out.println("ArrayList: " + newList);
    }
}
