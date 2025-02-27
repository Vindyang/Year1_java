import java.util.*;
import java.io.*;

public class Demo2 {
    //declare it
    public static void doX() throws FileNotFoundException {
        Scanner sc = new Scanner(new File("abc.txt"));
    } 

    public static void main(String[] args) throws FileNotFoundException {
        // try {
        doX();
        // } catch (FileNotFoundException e) {

        // }
    }
}
