import java.util.*;

// ArrayList: https://github.com/openjdk/jdk/blob/master/src/java.base/share/classes/java/util/ArrayList.java

public class Demo4 {
    public static void doX(int x) throws IllegalArgumentException {
        // List<String> container = new ArrayList<>(x);
        System.out.println("happy happy joy joy");
    }

    public static void main(String[] args) /* throws IllegalArgumentException */  {
        doX(-2);
    }
}
