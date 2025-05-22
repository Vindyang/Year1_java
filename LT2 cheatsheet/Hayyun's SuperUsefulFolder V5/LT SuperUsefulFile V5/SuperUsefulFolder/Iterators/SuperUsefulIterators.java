import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class SuperUsefulIterators {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("apple", "banana", "cherry"));

        // 1. Basic Iterator
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String item = it.next();
            System.out.println(item);
        }

        // 2. Remove items safely while iterating
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String item = it2.next();
            if (item.equals("banana")) {
                it2.remove(); // Safe remove
            }
        }
        System.out.println(list); // [apple, cherry]

        // 3. Enhanced for-loop (behind the scenes uses iterator)
        for (String fruit : list) {
            System.out.println(fruit);
        }

        // 4. ListIterator (More powerful - can go forward and backward)
        ListIterator<String> listIt = list.listIterator();
        while (listIt.hasNext()) {
            String item = listIt.next();
            System.out.println("Forward: " + item);
        }
        while (listIt.hasPrevious()) {
            String item = listIt.previous();
            System.out.println("Backward: " + item);
        }

        // 5. Useful Iterator methods
        /*
         * hasNext() -> returns true if more elements exist
         * next() -> returns the next element
         * remove() -> removes the last element returned by next()
         * 
         * (ListIterator Only:)
         * hasPrevious() -> true if there is an element before
         * previous() -> returns the previous element
         * add(element) -> add element at current position
         * set(element) -> replace last element returned
         */
    }
}
