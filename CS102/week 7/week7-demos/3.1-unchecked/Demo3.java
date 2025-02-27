import java.util.*;
//2 group of unchecked excpetion
//Error -> OutofMemoryError,StackOverflowError
//inputMismatchException = unchecked exception
//RuntimeException -> NullPointer, NumberFormatException, ArithmeticException
// if (s != null)
public class Demo3 {
    public static void main(String[] args) {
        try {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numerator:");
        int numerator = sc.nextInt();

        System.out.print("Enter denominator:");
        int denominator = sc.nextInt();


        System.out.println("" + numerator + "/" 
            + denominator + " = " + (numerator / denominator));
    } catch (InputMismatchException e) {
        System.out.println("Test");
    }
}
}
