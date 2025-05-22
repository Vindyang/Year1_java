import java.util.*;
import java.io.*;

public class ProductTest {
  public static void main(String[] args) {
    ArrayList<Product> products = new ArrayList<>();
    products.add(new Product("mango", 3, 1.2));
    products.add(new Product("cake", 3, 1.2));
    products.add(new Product("cheese", 3, 1.2));

    save(products, "data\\product.csv");
  }

  public static void save(ArrayList<Product> productList, String pathAndFileName) {
    // TODO: goes through products and saves each Product as a line in file
    // format: name,quantity,price

    try (PrintStream out = new PrintStream(new FileOutputStream(pathAndFileName, true))) {
      for (Product product : productList) {
        out.printf("%s, %d, %.2f%n", product.getName(), product.getQuantity(), product.getPrice());
      }
    } catch (FileNotFoundException e) {
      System.out.println("File is not found");
    }

  }
}
