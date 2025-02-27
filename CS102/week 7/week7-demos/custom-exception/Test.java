import java.io.*;
import java.util.*;

/*
 * class ParadeException extends Exception {}
 *  public class PersonaldataAccessObject{
 * public void addPerson(String name, int age) throws ParadeException
 * }
 */

public class Test {
    public static void doX() throws TiredException{
        // throw new TiredException("never sleep last night");
        try {
            Scanner sc = new Scanner(new File("abc.txt"));
        } catch(FileNotFoundException e) {
            // throw new TiredException("never sleep");
            throw new TiredException("never sleep", e);
        }
    }
    
    public static void main(String[] args) /*throws TiredException*/{
        try {
        doX();
    } catch (TiredException e) {
        e.printStackTrace();
    }
} 
}
