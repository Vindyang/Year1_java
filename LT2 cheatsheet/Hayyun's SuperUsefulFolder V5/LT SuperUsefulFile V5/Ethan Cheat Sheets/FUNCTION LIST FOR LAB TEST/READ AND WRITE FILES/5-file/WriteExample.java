
import java.io.*;
import java.util.*;

public class WriteExample {
    public static void main(String[] args) throws FileNotFoundException{
        try (PrintStream out = new PrintStream(new FileOutputStream("out.txt", false))){ // true to append, false for override
            // override replaces the whole file not just a line
            out.println("ssg"); // same funtions as printing out
            // out.println(2);
            // out.println(",");
        } catch (FileNotFoundException e) { // this is for if the file is a directory, or no permissions to write to the file whatsoever
            System.out.println("File is not Found");
        }
    }
}
