import java.util.*;
import java.io.*;

public class ReverseFromFile {
    public static void main(String[] args) throws FileNotFoundException{
        Scanner sc = new Scanner(new File("numbers.txt"));
        sc.useDelimiter(",|\r\n|\n");
        while (sc.hasNextLine()) {
            String[] values = sc.nextLine().split(",");
            ArrayList<String> List = new ArrayList<>(Arrays.asList(values)); // converts array to arraylist
            for (int i = List.size() - 1; i > 0; i--) {
                System.out.print(List.get(i) + ",");
            }
            System.out.println(List.get(0));
        }
    }    
}
