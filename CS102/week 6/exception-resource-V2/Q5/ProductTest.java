import java.io.*;
import java.util.*;

public class ProductTest {
  public static void main(String[] args){
    ArrayList<Product> products = new ArrayList<>();
    products.add(new Product("apple", 3, 1.2));
    products.add(new Product("orange", 5, 3.2));
    products.add(new Product("pear", 2, 1.1));
  
    save(products,"data\\product.csv");
  }

  public static void save(ArrayList<Product> productList, String pathAndFileName){
    //TODO: goes through products and saves each Product as a line in file
    //format: name,quantity,price
   try (PrintStream out = new PrintStream(new FileOutputStream(new File(pathAndFileName), false))) {
            for (Product product : productList) {
                out.printf("%s,%d,%.2f%n",
                    product.getName(),
                    product.getQuantity(),
                    product.getPrice());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}
