import java.util.*;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first string:");
        String input1 = sc.nextLine();
        System.out.print("Enter the second string:");
        String input2 = sc.nextLine();
        System.out.println();

        if (matchStrings(input1, input2)) {
            System.out.println(input1.contains(input2));
            System.out.println("There is an alignment as shown above.");
        } else {
            System.out.println("No alignment can be found.");
        }
    }

    // This method returns true if str2 can be aligned with str1 
    // and false otherwise. If there is an alignment, this method 
    // also prints out the alignment. See the sample runs of the 
    // program for exact output of this method.
    public static boolean matchStrings(String str1, String str2) {
        // Modify the code below to return the correct value.
        int i = 0;
        int j = 0;
        StringBuilder result = new StringBuilder();

        //check if i and j is within the length of str1 and str2
        while (i < str1.length() && j < str2.length()) {
            //if the character at i and j is the same, append the character to result
            if (str1.charAt(i) == str2.charAt(j)) {
                result.append(str1.charAt(i));
                i++;
                j++;
            } else {
                result.append(" ");
                i++;
            }
        }

        //if j is equal to the length of str2, append the remaining characters in str1 to result
        if (j == str2.length()) {
            while(i < str1.length()) {
                result.append(" ");
                i++;
            }
            System.out.println(str1);
            System.out.println(result.toString());
            return true;
        } else {
            return false;
        }
    }

}
