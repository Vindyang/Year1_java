/*
 * NoClassDefFoundError
 * thrown when the class used by the program is available at compile time
 * but not run time.
 * To see example: java Test
 * 
 * StackOverflowError
 * occurs when the application stack continues to grow until it 
 * reaches the maximum limit. One possible cause is infinite recursion.
 * 
 * 
 */
public class ErrorDemo1 {
    public static void doX() {
        doX();
    }

    public static void main(String[] args) {
        doX();
    }
}
