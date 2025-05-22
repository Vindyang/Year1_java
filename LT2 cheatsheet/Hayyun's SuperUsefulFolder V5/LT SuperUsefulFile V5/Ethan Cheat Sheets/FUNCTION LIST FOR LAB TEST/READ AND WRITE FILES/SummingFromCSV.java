import java.io.*;
import java.util.*;
public class SummingFromCSV {
    public static void stockTaking (String fileNameAndPath) throws FileNotFoundException{
        Scanner sc = new Scanner(new File(fileNameAndPath));
        double totalcost = 0;
        int products = 0;
        while (sc.hasNext()) {
            String line = sc.nextLine();
            String[] values = line.split(",");
            System.out.print("There are " + Integer.parseInt(values[0]));
            products += Integer.parseInt(values[0]);
            System.out.print(" " + values[1] + " each cost $");
            System.out.printf("%.2f\n", Double.parseDouble(values[2]));
            totalcost += Double.parseDouble(values[2]) * Integer.parseInt(values[0]);
        }
        System.out.printf("There are %d products with a total value of $%.2f to be sold.\n", products, totalcost);
    }
    public static void main(String[] args) throws FileNotFoundException{
        stockTaking("C:\\Users\\limji\\Code\\CS102\\Week6\\ICE\\Q4\\product.csv");
    } 
}
