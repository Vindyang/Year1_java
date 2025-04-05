import java.util.*;

public class Test {
    public static void doSomething(Person[][] values) {
        values[1][0] = new Person(9);
        values[0] = new Person[] { new Person(10), new Person(11) };
        values = new Person[][] {
            { new Person(12), new Person(13) },
            { new Person(14), new Person(15) }
        };
    }

    public static void main(String[] args) {
        Person[] array = { new Person(3), new Person(4) };
        Person[][] values = { { new Person(1), new Person(2) }, array };

        array[0] = new Person(5);
        array = new Person[] { new Person(6), new Person(7) };

        doSomething(values);

        for (Person[] oneDim : values) {
            for (Person p : oneDim) {
                System.out.print(p);
            }
        }
    }
}
