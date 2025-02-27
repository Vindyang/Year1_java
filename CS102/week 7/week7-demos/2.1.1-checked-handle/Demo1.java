import java.util.*;
import java.io.*;

// checked exceptions must be 
// 1) handled
// 2) or declared

public class Demo1 {
    public static void main(String[] args) {
        try {
        Scanner sc = new Scanner(new File("abc.txt"));
        } catch(FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}