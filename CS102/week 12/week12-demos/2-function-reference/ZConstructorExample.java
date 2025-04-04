/**
 * Syntax:
 *      ClassName::new
 */
import java.util.Arrays;

public class ZConstructorExample {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie");
        String[] array = names.toArray(new String[names.length]);
        System.out.println(Arrays.toString(array));
    }
}
