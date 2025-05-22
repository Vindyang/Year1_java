// LinkedListUtility.java

// A Node class representing a node in a singly linked list
class Node {
    private int data;
    private Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }

    // Getter for data
    public int getData() {
        return data;
    }

    // Setter for data
    public void setData(int data) {
        this.data = data;
    }

    // Getter for next node
    public Node getNext() {
        return next;
    }

    // Setter for next node
    public void setNext(Node next) {
        this.next = next;
    }
}

// A utility class for common linked list operations
public class LinkedListUtility {

    // Print the linked list
    public static void print(Node head) {
        Node ptr = head;
        if (ptr == null) {
            System.out.println("null");
            return;
        }

        String output = "";
        while (ptr != null) {
            output += ptr.getData() + " -> ";
            ptr = ptr.getNext();
        }
        System.out.println(output + "null");
    }

    // Reverse a linked list
    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        Node next = null;

        while (curr != null) {
            next = curr.getNext();
            curr.setNext(prev);
            prev = curr;
            curr = next;
        }

        return prev;
    }

    // Interleave the two halves of the linked list
    public static void interleave(Node head) {
        Node curr = head;
        Node slow = head;
        Node fast = head;

        // Find the halfway point using the slow-fast pointer method
        while (fast != null && fast.getNext() != null && fast.getNext().getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        // Split the list into two halves
        Node half = slow.getNext();
        slow.setNext(null);

        // Reverse the second half
        Node end = reverse(half);

        // Interleave the two halves
        while (curr != null && end != null) {
            Node nextEnd = end.getNext();
            Node next = curr.getNext();
            curr.setNext(end);
            end.setNext(next);
            curr = next;
            end = nextEnd;
        }
    }

    // Find the middle node of a linked list
    public static Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        return slow;
    }

    // Merge two sorted linked lists into one sorted list
    public static Node mergeSortedLists(Node l1, Node l2) {
        Node dummy = new Node(0);
        Node current = dummy;

        while (l1 != null && l2 != null) {
            if (l1.getData() < l2.getData()) {
                current.setNext(l1);
                l1 = l1.getNext();
            } else {
                current.setNext(l2);
                l2 = l2.getNext();
            }
            current = current.getNext();
        }

        if (l1 != null) {
            current.setNext(l1);
        } else {
            current.setNext(l2);
        }

        return dummy.getNext();
    }

    // Remove duplicate nodes from a sorted linked list
    public static void removeDuplicates(Node head) {
        Node current = head;

        while (current != null && current.getNext() != null) {
            if (current.getData() == current.getNext().getData()) {
                current.setNext(current.getNext().getNext());
            } else {
                current = current.getNext();
            }
        }
    }

    // Insert a node at the end of the linked list
    public static void insertAtEnd(Node head, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(newNode);
    }

    // Insert a node at a given position (1-based index)
    public static void insertAtPosition(Node head, int data, int position) {
        Node newNode = new Node(data);
        if (position == 1) {
            newNode.setNext(head);
            head = newNode;
            return;
        }

        Node current = head;
        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.getNext();
        }

        if (current == null)
            return;

        newNode.setNext(current.getNext());
        current.setNext(newNode);
    }

    // Delete a node at a given position (1-based index)
    public static void deleteAtPosition(Node head, int position) {
        if (head == null)
            return;

        Node current = head;
        if (position == 1) {
            head = current.getNext();
            return;
        }

        for (int i = 1; current != null && i < position - 1; i++) {
            current = current.getNext();
        }

        if (current == null || current.getNext() == null)
            return;

        Node next = current.getNext().getNext();
        current.setNext(next);
    }

    // Sort the linked list in natural order using Merge Sort
    public static Node mergeSort(Node head) {
        if (head == null || head.getNext() == null) {
            return head;
        }

        Node middle = getMiddle(head);
        Node nextOfMiddle = middle.getNext();
        middle.setNext(null);

        Node left = mergeSort(head);
        Node right = mergeSort(nextOfMiddle);

        return merge(left, right);
    }

    // Helper method to find the middle node
    public static Node getMiddle(Node head) {
        if (head == null)
            return head;

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        return slow;
    }

    // Helper method to merge two sorted lists
    public static Node merge(Node left, Node right) {
        Node result = null;

        if (left == null)
            return right;
        if (right == null)
            return left;

        if (left.getData() <= right.getData()) {
            result = left;
            result.setNext(merge(left.getNext(), right));
        } else {
            result = right;
            result.setNext(merge(left, right.getNext()));
        }

        return result;
    }
}