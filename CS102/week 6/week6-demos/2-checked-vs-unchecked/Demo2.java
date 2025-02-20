import java.util.*;
import java.io.*;

public class Demo2 {
    public static void doSomething() throws FileNotFoundException {
        Scanner sc = new Scanner(new File("fruit.txt"));
    }
    public static void main(String[] args) throws FileNotFoundException {
        // String[] arr = {"apple", "orange", "pear"};
        // List<String> sList = Arrays.asList(arr);
        //first way - try catch
        //try {
        // Scanner sc = new Scanner(new File("fruit.txt"));
        // } catch (FileNotFoundException e) {
        doSomething();
        //     System.out.println("File not found");
        //}
    }
}
