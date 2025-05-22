import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class RemoveDuplicates {

    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {
        // Convert ArrayList to HashSet to remove duplicates
        HashSet<T> set = new HashSet<>(list);
        
        // Convert HashSet back to ArrayList and return
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {
        // Create a sample ArrayList with duplicates
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple");
        list.add("Orange");
        list.add("Banana");

        // Remove duplicates and convert back to ArrayList
        ArrayList<String> uniqueList = removeDuplicates(list);

        // Now you can use uniqueList, which contains no duplicates
    }
}
