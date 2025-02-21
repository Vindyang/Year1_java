import java.util.Scanner;
import java.io.*;

public class Sum {
    public static void main(String[] args) throws FileNotFoundException {        
        //scanner for user input
        Scanner scanner = new Scanner(System.in);
        boolean fileFound = false;

        /*if the inputted filename is invalid, it will keep on looping
         until the user enter the correct filename
        */
        while (!fileFound) {
        System.out.print("Enter filename: ");
        String filename = scanner.nextLine();

        try (Scanner fileScanner = new Scanner(new File(filename))) {
            //initialize sum to 0
            int sum = 0;
            //checks the value inside the file whether it is an integer
            while (fileScanner.hasNextInt()) {
                //read the next integer from the file
                int number = fileScanner.nextInt();
                sum += number;
            }
            System.out.println("The sum is: " + sum);
            //this will exit the loop if the entered filename is correct
            fileFound = true;
        } catch (FileNotFoundException e) {
            System.out.println(filename + " is invalid");
        }
        }
        scanner.close();
    }
}