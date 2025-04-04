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

public class ReduceExample {
    public static void main(String[] args) {
        int[] numbers = {2, 3, 4, 5};

        // Reduce to find the product of all numbers
        

        System.out.println("Product of numbers: " + product);

    }
}