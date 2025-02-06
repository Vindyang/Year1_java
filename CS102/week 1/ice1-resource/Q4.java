import java.util.Scanner;

public class Q4 {

    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);
        int product = 1;
        int number;

        //get the user's first input
        System.out.print("Enter number: ");
        number = scanner.nextInt();

        //this loop will check if the first number is positive or not
        if (number <= 0) {
            System.out.println("No positive number entered.");
            scanner.close();
            return 0;
        }

        //include the first positive number in the product
        product *= number;
        //this loop will keep running until the user enters a non-positive number
        while (true) {
            System.out.print("Enter number: ");
            number = scanner.nextInt();
            if (number <= 0) {
                //exit the loop if a non-positive number is entered
                break; 
            }
            //multiply the product by the entered positive number
            product *= number; 
        }

        System.out.println("Program ended");
        scanner.close();
         //return the accumulated product
        return product;
    }

    public static void main(String[] args) {
        int product = getUserInput();
        //only print the product if positive numbers were entered
        if (product > 0) { 
            System.out.println("The product of the numbers is " + product);
        }
    }
}