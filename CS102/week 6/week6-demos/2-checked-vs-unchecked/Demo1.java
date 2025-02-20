/**
 * java.lang.Object
 *      java.lang.Throwable
 *           java.lang.RuntimeException
 *                java.lang.ArithmeticException
 */
public class Demo1 {
    // unchecked by the compiler, the compilter doesnt check if you handle it
    // checked by the compiler, the compilter doesnt check if you handle it
    public static void main(String[] args) {
        int x = 1;
        int y = 0;
        System.out.println(x/y);
    }
}
