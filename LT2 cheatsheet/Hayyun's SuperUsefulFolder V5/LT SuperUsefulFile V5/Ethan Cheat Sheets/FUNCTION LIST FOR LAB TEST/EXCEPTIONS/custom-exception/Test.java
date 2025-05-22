import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Test {
    public static void doX() throws StressException {
        try {
            Scanner sc = new Scanner(new File("abc.txt"));
        
        } catch (FileNotFoundException e) {
            throw new StressException("Tired", e);  // nested exception
        }
               
    }
    public static void main(String[] args) {
        try {
            doX();
        } catch (StressException e) {
            //recover from Stress
            e.printStackTrace();
        }
        // } catch (FileNotFoundException e) {
        //     //recover from FNF
        // }
    }
}
