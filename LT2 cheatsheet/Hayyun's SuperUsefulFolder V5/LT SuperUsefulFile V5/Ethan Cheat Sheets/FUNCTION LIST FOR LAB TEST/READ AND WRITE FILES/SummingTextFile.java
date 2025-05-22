import java.io.*;
import java.util.*;

public class SummingTextFile {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in); // always throws FNFE because it cannot guarantee at compile time
        // System.out.println(word);
        Boolean done = false;
        while (!done) {
            System.out.print("Enter filename> ");
            String word = user.nextLine().toString();
            try {
                Scanner sc = new Scanner(new File(word));
         
                sc.useDelimiter(",|\r\n|\n"); // \r moves cursor to beginning of line \n moves to next line
                while (sc.hasNextLine()) {
                    String[] values = sc.nextLine().split(",");
                    // System.out.println(values);
                    int sum = 0;
                    for (String value : values) {
                        sum += Integer.parseInt(value);
                    } 
                    System.out.println(sum);
                }
                done = true;
            } catch (FileNotFoundException e) {
                System.out.println(word + " is invalid");
            }
        }
    }
}

