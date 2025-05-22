import java.io.*;
import java.util.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class FileReaderExample {
    public static void main(String[] args) {
        try {
            // Writing to a file using PrintStream
            PrintStream ps = new PrintStream(new File("output.txt"));
            ps.println("Hello, World!");
            ps.println(123);
            ps.println(45.67);
            ps.close();
            System.out.println("Data written to output.txt using PrintStream.");

            // BufferedReader Example
            BufferedReader br = new BufferedReader(new FileReader("board.txt"));
            String line;

            // readLine()
            while ((line = br.readLine()) != null) {
                System.out.println("Read line: " + line);
            }
            br.close();

            // Writing to a file using FileWriter
            FileWriter fw = new FileWriter("output2.txt");
            fw.write("This is a test file.\n");
            fw.write("Another line of text.\n");
            fw.close();
            System.out.println("Data written to output2.txt using FileWriter.");

            // Scanner Example
            Scanner scanner = new Scanner(new File("board.txt"));

            // hasNextLine() and nextLine()
            while (scanner.hasNextLine()) {
                System.out.println("Scanner Read line: " + scanner.nextLine());
            }
            scanner.close();

            // Scanner reading tokens
            Scanner tokenScanner = new Scanner(new File("board.txt"));
            while (tokenScanner.hasNext()) {
                System.out.println("Token: " + tokenScanner.next());
            }
            tokenScanner.close();

            // Scanner reading integers
            Scanner intScanner = new Scanner(new File("numbers.txt"));
            while (intScanner.hasNextInt()) {
                System.out.println("Integer: " + intScanner.nextInt());
            }
            intScanner.close();

            // Scanner with delimiter example
            Scanner sc = new Scanner(new File("inv.txt"));
            sc.useDelimiter(",|\r\n|\n"); // Delimiters: comma, Windows new line (\r\n), Unix new line (\n)

            while (sc.hasNext()) {
                System.out.println("Echo: " + sc.next());
                if (sc.hasNextInt()) {
                    System.out.println("Echo Int: " + sc.nextInt());
                }
                if (sc.hasNextDouble()) {
                    System.out.println("Echo Double: " + sc.nextDouble());
                }
            }
            sc.close();

            /* Explanation of delimiters:
             * A delimiter in Scanner defines how input is split into tokens.
             * - ","   : Splits input on commas
             * - "\r\n" : Handles Windows-style line breaks (Carriage Return + New Line)
             * - "\n"   : Handles Unix-style line breaks
             * This allows for parsing CSV-style files where values are separated by commas and lines by newlines.
             */

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
