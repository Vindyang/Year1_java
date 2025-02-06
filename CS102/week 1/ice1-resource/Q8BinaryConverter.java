import java.util.Scanner;

public class Q8BinaryConverter {
    public static void main(String[] args)
    {
        //take in user input
        System.out.println("Enter a number: ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        scanner.close();
 
        //use of toBinaryString() method to convert int to binary
        System.out.println(Integer.toBinaryString(num));
    }
  }
  