import java.util.Scanner; // Scanner for user input

public class Q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) { // Keep running until the condition is met
            System.out.print("Enter first word: ");
            String firstWord = scanner.nextLine();

            System.out.print("Enter second word: ");
            String secondWord = scanner.nextLine();

            //https://www.w3schools.com/java/tryjava.asp?filename=demo_ref_string_length
            // Check if both words have at least two characters
            if (firstWord.length() >= 2 && secondWord.length() >= 2) {
                String letter1 = firstWord.substring(0, 2); // Extract first two letters of firstWord
                String letter2 = secondWord.substring(0, 2); // Extract first two letters of secondWord

                // Check if the first two letters are the same 
                if (letter1.equals(letter2)) {
                    System.out.println("Bingo");
                    break; 
                } else {
                    System.out.println("Try again");
                }
            } else {
                System.out.println("One or both words are too short. Please try again.");
            }
        }

        scanner.close(); // Close the scanner
    }
}