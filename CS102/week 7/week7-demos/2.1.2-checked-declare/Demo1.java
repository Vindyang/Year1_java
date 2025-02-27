import java.util.*;
import java.io.*;

// checked exceptions must be 
// 1) handled
// 2) or declared

public class Demo1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("abc.txt"));
    }
}