/*
 * 1. Understand that for-each loop accepts any objects that
 *    accepts an Iterable object
 */

import java.util.*;

class Container implements Iterable<String> {
    private List<String> values = List.of("apple", "orange", "pear");

    public Iterator<String> iterator() {
        return values.iterator();
    }
}

public class Demo4 {
    public static void main(String[] args) {
        Container c = new Container();
        for (String s: c) {
            System.out.println(s);
        }
    }
}
