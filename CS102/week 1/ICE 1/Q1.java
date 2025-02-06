import java.util.Scanner; // Scanner for user input

public class Q1 {

    //https://pwskills.com/blog/how-to-take-input-from-users-in-java/
    public static int getUserInput() {
        //create scanner to read input from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");

        //read the user’s input as an integer
        int number = scanner.nextInt();
        scanner.close();
        return number;
    }

    //method to calculate the sum of number
    public static int sumOfDigits(int number) {
        number = Math.abs(number); //handle negative numbers
        int totalSum = 0;

        while (number > 0) {
            int digit = number % 10; //get the last digit
            totalSum += digit;
            number = number / 10;
        }

        return totalSum;
    }

    public static void main (String[] args) {
        //call the getUserInput method to get user input
        int number = getUserInput();
        
        //call the sumOfDigits method to calculate the sum of the digits of the number
        int sum = sumOfDigits(number);
        System.out.println("The sum of the digits of " + number + " is " + sum);
    }
}

