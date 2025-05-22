import java.util.*;
import java.io.*;
import javax.swing.filechooser.FileNameExtensionFilter;

// to quit:
// MacOS:   ctrl + d
// Windows: ctrl + z

// enter key in input does \r\n
// \r is carriage return, move from column n to column 0 (right to left), \n moves to new line (row) (FOR WINDOWS)
public class ReadExample {
    public static void main(String[] args) throws FileNotFoundException { // much better to do try catch though
        Scanner sc = new Scanner(new File("inv.txt"));
        // regular expression
        // | - OR
        sc.useDelimiter(",|\r\n|\n"); // makes it return value by value
        while (sc.hasNext()) {
            System.out.println("echo: " + sc.next());
            System.out.println("echo: " + sc.nextInt());
            System.out.println("echo: " + sc.nextDouble());
        } 


        // while (sc.hasNext()) {
        //     Scanner lineScanner = new Scanner(sc.nextLine()); //opening a string not a file so no need to close
        //     lineScanner.useDelimiter(",");
        //     while (lineScanner.hasNext()) { 
        //          System.out.println("echo: " + lineScanner.next());
        //          System.out.println("echo: " + lineScanner.nextInt());
        //          System.out.println("echo: " + lineScanner.nextDouble());
        //      }
            // ALTERNATIVELY
        //          String line = sc.nextLine(); //read and discard the end-of-line char
        //          String[] values = line.split(",");
        //          System.out.println(values[0]);
        //          System.out.println(Integer.parseInt(values[1]));
        //          System.out.println(Double.parseDouble(values[2]));
            
        // }

    }
}
