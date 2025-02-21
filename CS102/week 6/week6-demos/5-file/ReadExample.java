import java.util.*;
import java.io.*;

// to quit:
// MacOS:   ctrl + d
// Windows: ctrl + z
public class ReadExample {
    public static void main(String[] args) {
        // try (Door d = new Door()) {
        //     System.out.println("something");
        // }
        // System.out.println("something else");
        //try {/* instance of AutoClosable */} {
        //}
        //try with resource
        // try (Scanner sc = new Scanner(new File("fruit.txt"))) {
        //     while (sc.hasNext()) {
        //         System.out.println("echo: " + sc.nextLine());
        //     }
        // } catch (FileNotFoundException e) {
        //     System.out.println("File not found");
        // }
        try (Scanner sc = new Scanner(new File("inv.txt"))) {
            sc.useDelimiter(",|\r\n|\n");
            while(sc.hasNext()) {
                System.out.println("echo: " + sc.next()); //apple orange pear
                System.out.println("echo: " + sc.next()); //2 3 10
                System.out.println("echo: " + sc.next()); //0.5 0.7 0.6
                System.out.println("=====");
            }
        } catch (IOException e) { //file not found exception
            System.out.println("File not found");
        }
        // try (Scanner sc = new Scanner(new File("inv.txt"))) {
        //     while(sc.hasNext()) {
        //         String line = sc.nextLine();
        //         // System.out.println("echo: " + line); //apple,2,0.5
        //         String[] values = line.split(",");
        //         System.out.println("echo: " + values[0]); //apple orange pear
        //         System.out.println("echo: " + Integer.parseInt(values[1])); //2 3 10
        //         System.out.println("echo: " + Double.parseDouble(values[2])); //0.5 0.7 0.6
        //         System.out.println("=====");
        //     }
        // } catch (IOException e) { //file not found exception
        //     System.out.println("File not found");
        // }
    }
    // public static void main(String[] args){
    //     Scanner sc = null;
    //     // Scanner sc = new Scanner(System.in);
    //     try {
    //     sc = new Scanner(new File("fruit.txt"));
    //     while (sc.hasNext()) {
    //         System.out.println("echo: " + sc.nextLine());
    //     } 
    // } catch (FileNotFoundException e ) {
    //     System.out.println("File not found");
    // } finally {
    //     if (sc != null) {
    //      sc.close();
    //     }
    // }
    // }
}
