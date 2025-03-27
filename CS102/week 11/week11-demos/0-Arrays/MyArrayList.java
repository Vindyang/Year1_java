import java.util.Arrays;

// java.util.ArrayList -> google java.util.ArrayList source code
public class MyArrayList {
    private static final int INITIAL_CAPACITY = 5;
    private static final double GROWTH_RATE = 0.5; // i.e. 50%
    private Object[] data;
    private int size;

    public MyArrayList() {
        data = new Object[INITIAL_CAPACITY]; 
        size = 0;
    }

    public void add(Object value) {
        if (size == data.length) {
            resize();
        }
        data[size++] = value;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return data[index];
    }

    public void set(int index, Object value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        data[index] = value;
    }

    public int size() {
        return size;
    }

    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[size - 1] = null; 
        size--;
    }

    private void resize() {
        // To be complete
        // 1.5 * 3 = 4.5
        // {1, 3, 5}
        // {1, 3, 5,0}
        Object[] newData = new Object[(int)(data.length * ( 1 + GROWTH_RATE))];
        System.arraycopy(data, 0, newData, 0, data.length);

        data = newData;
    }

    public String toString() {
       return Arrays.toString(data);
    }

    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();
        list.add("Hello"); //[Hello, null, null, null, null]
        list.add("Hello"); //[Hello, Hello, null, null, null]
        list.add("Hello"); //[Hello, Hello, Hello, null, null]
        list.add("Hello"); //[Hello, Hello, Hello, Hello, null]
        list.add("Hello"); //[Hello, Hello, Hello, Hello, Hello]

        // list.add(42);
        // list.add(3.14);
        System.out.println(list); 
        list.add("Hello");

        // list.remove(1);
        System.out.println(list); 

        System.out.println("Element at index 1: " + list.get(1)); // Output: 3.14
    }
}
