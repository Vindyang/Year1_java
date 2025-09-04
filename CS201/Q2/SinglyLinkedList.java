public class SinglyLinkedList<E> {
    
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public SinglyLinkedList(){

    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public E first(){
        if (isEmpty()){
            return null;
        } 
        return head.getElement();
    }

    public E last(){
        if (isEmpty()){
            return null;
        }
        return tail.getElement();
    }

    public void addFirst(E e){
        head = new Node<>(e, head);

        if (isEmpty()){
            tail = head;
        }
        size++;
    }

    public void addLast(E e){
        Node<E> newest = new Node<>(e, null);
        if (isEmpty()){
            head = newest;
        } else {
            tail.setNext(newest);
        }
        tail = newest;
        size++;
    }

    public E removeFirst(){
        if (isEmpty()){
            return null;
        }

        E answer = head.getElement();
        head = head.getNext();
        size--;

        if (isEmpty()){
            tail = null;
        }
        return answer;
    }

    // Write your codes below
    // 1. Write a method named toString to print out the elements starting from the head element
    public String toString(){
        // Create a StringBuilder to hold the string representation
        StringBuilder sb = new StringBuilder();
        // Traverse the linked list from head to tail
        Node<E> current = head;
        // if the current node is not null, append the element to the StringBuilder
        while (current != null) {
            sb.append(current.getElement());
            // set the "current" node to the next node
            current = current.getNext();
        }
        return sb.toString();
    }
    // 2. Write a method named removeLast that removes the last element
    public E removeLast(){
        // if it is empty, return null
        if (isEmpty()) {
            return null;
        }
        // if there is only one element, remove it and update head and tail to null
        if (size == 1) {
            E answer = head.getElement();
            head = null;
            tail = null;
            size--;
            return answer;
        }
        // Traverse the linked list to find the second last node
        Node<E> current = head;
        while (current.getNext() != tail) {
            current = current.getNext();
        }
        // current is now the second last node
        E answer = tail.getElement();
        tail = current;
        tail.setNext(null);
        size--;
        return answer;
    }
    // 3. Write a method named reverse that reverse the sequence of all the elements
    public void reverse(){       
        // if the list is empty or has only one element, do nothing
        if (isEmpty() || size == 1) {
            return;
        }
        // Initialize three pointers: prev, current, and next
        Node<E> prev = null;
        Node<E> current = head;
        Node<E> next = null;
        // Update the tail to be the current head
        tail = head;
        // while the current not is not null the pointer will traverse the list depending on their function
        while (current != null) {
            // saves the next node in the list
            next = current.getNext();
            // reverse the link instead of pointing to the next node
            current.setNext(prev);
            // moves the prev pointer forward to the current node
            prev = current;
            // moves the current pointer forward to the next node
            current = next;
        }
        head = prev;
    }
}