import java.util.Scanner;
import java.io.*;

public class Delimiter {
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
            String line;

            //checks the file and go through each line
            while (fileScanner.hasNextLine()) {
                line = fileScanner.nextLine();
                Scanner lineScanner = new Scanner(line);
                lineScanner.useDelimiter(",|\r\n|\n");
                int lineSum = 0;

            //checks the value is a valid integer and sum it 
            while (lineScanner.hasNextInt()) {
               lineSum += lineScanner.nextInt();
            }
            System.out.println(lineSum);
            //this will exit the loop if the entered filename is correct
            fileFound = true;
            lineScanner.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println(filename + " is invalid");
        }
        }
        scanner.close();
    }
}