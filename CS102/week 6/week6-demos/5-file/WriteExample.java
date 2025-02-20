
import java.io.*;

public class WriteExample {
    public static void main(String[] args) throws FileNotFoundException {
        try (
        PrintStream out = new PrintStream(new FileOutputStream(new File("out.txt"), false))) {
        out.println("String,");
        out.println(2);
        out.println(",");
        out.println(2.3);
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}
