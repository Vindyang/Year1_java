

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class WriteFile {
    public static void main(String[] args) {
        try {
            // true - append
            // false - overwrite
            PrintStream out = new PrintStream(new FileOutputStream("out.txt", true));
            out.println("apple");
            out.printf("%s, %d, %.2f\n", name, qty, price);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    } 
}
