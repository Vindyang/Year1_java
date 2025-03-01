
/*
 * 1. reverse()
 * 2. interleave()
 */
public class LinkedListUtility {
    public static void print(Node head) {
        Node ptr = head;
        if (ptr == null) {
            System.out.println(ptr);
        }

        String output = "";
        while (ptr != null) {
            output += ptr.getData() + " -> ";
            ptr = ptr.getNext();
        }


        System.out.println(output + "null");
    }

    public static Node reverse(Node head) {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.getNext();
            current.setNext(prev);
            prev = current;
            current = next;
        }
       return prev;


    }

    public static Node interleave(Node head) {
        // Find middle of the list
        Node slow = head;
        Node fast = head;
        Node prev = null;

        while(fast != null && fast.getNext() != null) {
            prev =  slow;
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        //Split linked list into 2, and reverse the 2nd half of linked list
        Node secondHalf = slow;
        prev.setNext(null); // End first half of linked list
        secondHalf = reverse(secondHalf);

        // Merge the two halves
        Node first = head;
        Node second = secondHalf;

        while(second != null) {
            Node temp1 = first.getNext();
            Node temp2 = second.getNext();

            first.setNext(second);
            second.setNext(temp1);
            
            first = temp1;
            second = temp2;
        }
        return head;
    }


}
