import java.util.*;
import java.io.*;

public class ReadFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter filename> "); // numbers.txt
        String filename = sc.nextLine();

        try (Scanner fileSc = new Scanner(new File(filename))) {
            while (fileSc.hasNext()) {
                
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
     
}
