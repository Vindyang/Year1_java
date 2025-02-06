import java.util.Scanner;

public class Q5 {

    
    public static void main(String[] args) {
        //create scanner to read input from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size: ");
        int size = scanner.nextInt();
        scanner.close();

        //initialize variable for section B and C
        int numB = 123;
        StringBuilder resultC = new StringBuilder();


        System.out.println("Section (A):");
        System.out.println("Section (B):");
        System.out.println("Section (C):");

        //https://stackoverflow.com/questions/10813154/how-do-i-convert-a-number-to-a-letter-in-java
        for (int i = 0; i < size; i++) {
            /*('a' + (i % 26)) using 'a' will set the starting point of the program to a
            (i % 26) will make sure that the result will be between 0 and 26
            ('a' + (i % 26)) will add the result of modulo to the 'a'
            (char) will convert the result from integer and cast back to char
            */
            //section A
            char currentChar = (char) ('a' + (i % 26)); 
            System.out.append(currentChar).append(" ");

            //section B
            System.out.print(numB + " ");
            numB += 111;

            //section C
            resultC.append(i + 1);
            System.out.print(resultC + " ");

            //make new line after each iteration
            System.out.println();
        }
    }
}