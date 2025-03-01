import java.util.*;

public class ConvertArrayToList {
    public static void main(String[] args) {
        {// Fixed sized array --> Cannot add/remove elements dynamically
            String[] array = { "Apple", "Banana", "Cherry" };

            // Converts array to become list for modification
            List<String> mutableList = new ArrayList<>(Arrays.asList(array));

            /*
             * Modify elements: mutableList.set(0, "Orange"); ✅
             * Add elements: mutableList.add("Grapes"); ✅
             * Remove elements: mutableList.remove("Banana"); ✅
             * 
             */

            mutableList.add("Grapes");
            String[] newArray = mutableList.toArray(new String[0]);

            System.out.println(Arrays.toString(newArray));

        }
    }

}
