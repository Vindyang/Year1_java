
/**
 * https://docs.oracle.com/javase/8/docs/api/java/util/function/BinaryOperator.html
 * 
 * @FunctionalInterface
 * public interface BiFunction<T, U, R> {
 *     R apply(T t, U u);
 * }
 *
 * @FunctionalInterface
 * public interface BinaryOperator<T> extends BiFunction<T, T, T> {
 * }
 * 
 */

import java.util.*;
import java.util.stream.*;

public class ReduceExample2 {
    public static void main(String[] args) {
        List<String> words = List.of("I ", "love ", "Java!");

        // TBD

        System.out.println(result);

    }
}