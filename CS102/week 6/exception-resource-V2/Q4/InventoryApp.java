import java.util.Scanner;
import java.io.*;

public class InventoryApp {
    public static void main(String[] args) throws FileNotFoundException {
        int totalProduct = 0;
        double totalPrice = 0;

        try (Scanner sc = new Scanner(new File("product.csv"))) {
            String line;

            while (sc.hasNextLine()) {
                line = sc.nextLine();
                String[] product = line.split(",");
                System.out.printf("There are " + product[0] + " " + product[1] + ", " + "each cost $%.2f%n", Double.parseDouble(product[2]));
                
                //total product inside the file
                totalProduct = totalProduct + Integer.parseInt(product[0]);

                //total prices of the product
                totalPrice = totalPrice + Integer.parseInt(product[0]) * Double.parseDouble(product[2]);
                
            }
            System.out.printf("There are " + totalProduct + " products with a total value of $%.2f to be sold.", totalPrice );

        }
    }


}
