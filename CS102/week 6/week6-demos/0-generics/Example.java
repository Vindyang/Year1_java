class StringContainer {
    private String instance;

    public StringContainer(String instance) {
        this.instance = instance;
    }

    public String toString() {
        return "" + instance;
    }
}

class IntegerContainer {
    private int instance;

    public IntegerContainer(int instance) {
        this.instance = instance;
    }

    public String toString() {
        return "" + instance;
    }
}

//T - Type, E - Element
class Container<T> {
    private T instance;

    public Container(T instance) {
        this.instance = instance;
    }

    public String toString() {
        return "" + instance;
    }
}

public class Example {
    public static void main(String[] args) {
        //DRY - Don't Repeat Yourself
        Container<String> c1 = new Container<>("apple");
        // StringContainer c1 = new StringContainer("apple");
        System.out.println(c1);

        // IntegerContainer c2 = new IntegerContainer(2);
        Container<Integer> c2 = new Container<>(2);
        System.out.println(c2);
    }
}
