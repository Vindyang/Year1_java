import java.util.LinkedList;

public class SuperUsefulLinkedList {
    public static void main(String[] args) {
        // 1. Initialization
        LinkedList<String> linkedList = new LinkedList<>();

        // 2. Add Elements
        linkedList.add("apple"); // Add to end
        linkedList.addFirst("banana"); // Add to beginning
        linkedList.addLast("cherry"); // Add to end (same as add())

        // 3. Access Elements
        System.out.println(linkedList.get(0)); // Get element at index 0
        System.out.println(linkedList.getFirst()); // Get first element
        System.out.println(linkedList.getLast()); // Get last element

        // 4. Remove Elements
        linkedList.remove(); // Remove first element
        linkedList.remove(0); // Remove at index
        linkedList.removeFirst(); // Remove first element
        linkedList.removeLast(); // Remove last element

        // 5. Size
        System.out.println(linkedList.size()); // Number of elements

        // 6. Check if Empty
        System.out.println(linkedList.isEmpty());

        // 7. Search
        linkedList.add("apple");
        linkedList.add("banana");
        System.out.println(linkedList.contains("apple")); // true
        System.out.println(linkedList.indexOf("banana")); // index of first "banana"

        // 8. Loop through LinkedList

        // Normal for-loop
        for (int i = 0; i < linkedList.size(); i++) {
            System.out.println(linkedList.get(i));
        }

        // Enhanced for-loop
        for (String item : linkedList) {
            System.out.println(item);
        }

        // Using Iterator
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }


        // Reversing
        LinkedList<Integer> reversed = new LinkedList<>();
        for (Integer num : list) {
            reversed.addFirst(num);
        }

        // Matching a condition
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() > 5) {
                it.remove();
            }
        }

        // Merging a linked list
        list1.addAll(list2);

        // Check whether it is a palindrome
        public static boolean isPalindrome(LinkedList<Character> list) {
            int left = 0;
            int right = list.size() - 1;
    
            while (left < right) {
                if (!list.get(left).equals(list.get(right))) {
                    return false;
                }
                left++;
                right--;
            }
            return true;
        }

        // 9. Useful LinkedList Methods
        /*
         * add(element) -> Add to end
         * addFirst(element) -> Add to beginning
         * addLast(element) -> Add to end
         * get(index) -> Get element at index
         * getFirst() -> Get first element
         * getLast() -> Get last element
         * remove() -> Remove first element
         * remove(index) -> Remove element at index
         * removeFirst() -> Remove first element
         * removeLast() -> Remove last element
         * contains(element) -> Check if contains
         * indexOf(element) -> Find index of element
         * size() -> Number of elements
         * isEmpty() -> Check if empty
         * iterator() -> Get iterator
         */

        list.peek(); // Get first element (null if empty)
        list.peekFirst(); // Same as peek
        list.peekLast(); // Get last element (null if empty)

        list.poll(); // Remove and return first element (null if empty)
        list.pollFirst(); // Same as poll
        list.pollLast(); // Remove and return last element
    }
}
