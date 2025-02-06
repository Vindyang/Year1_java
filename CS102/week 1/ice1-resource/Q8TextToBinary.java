import java.util.*;

//the program handles only positive decimals
public class Q8TextToBinary {
    public static void main(String[] args) {
        //take in user input
        Scanner scanner = new Scanner (System.in);
        System.out.println("Enter Sentence: ");
        String sentence = scanner.nextLine();
        scanner.close();

        /*convert the sentence to binary
         toCharArray() breaks up the word into individual letter
        */
        char[] charArray = sentence.toCharArray();
        //keep the for loop to loop through the charArray
        for (int i = 0; i < charArray.length; i++) {
            //Integer.toBinaryString(charArray[i]) converts the character to binary.
            System.out.print(Integer.toBinaryString(charArray[i]) + " ");
        }
    }
}