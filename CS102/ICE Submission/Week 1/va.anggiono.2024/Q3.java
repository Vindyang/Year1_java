import java.util.Scanner;

public class Q3 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Sentence: ");
        
        String sentence = scanner.nextLine();
        scanner.close();

        //split the strings into array of strings
        String wordArray[] = sentence.split(" ");
        /*int i = wordArray.length - 1 will start from index of the last word
        instead of the number of words in the array
        i >= 0 will stop when the index if it is >= 0
        i-- will decrement the index by 1 each time the loop runs
        */
        for (int i = wordArray.length - 1; i >= 0; i--) {
            System.out.print(wordArray[i]);
            // will add space between words when index is greater than 0
            if (i > 0) {
                System.out.print(" ");
            }
        }
    }
}
