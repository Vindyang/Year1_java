import java.util.*;
import java.io.*;

public class TextFileReaderSpeed {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        String fileNameAndPath = "data/students.txt";
        File f = new File(fileNameAndPath);

        try {
            Scanner sc = new Scanner(new File(fileNameAndPath));
            System.out.println("Yes, " + fileNameAndPath + " exists");
        } catch (FileNotFoundException e) {
            System.out.println("No " + fileNameAndPath + " does not exist");
        }
        long end = System.currentTimeMillis();
        System.out.println(end - start);
    }
}
