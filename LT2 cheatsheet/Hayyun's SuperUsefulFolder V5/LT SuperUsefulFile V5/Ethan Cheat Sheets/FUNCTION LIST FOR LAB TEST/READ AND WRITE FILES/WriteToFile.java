import java.io.*;
import java.util.*;
public class WriteToFile {
    public static void save(ArrayList<Product> productList, String pathAndFileName) throws IOException{
        //TODO: goes through products and saves each Product as a line in file
        //format: name,quantity,price
        FileWriter fw = new FileWriter(pathAndFileName);
        for (int i = 0; i < productList.size(); i++) {
          fw.write(productList.get(i).getName() + "," + productList.get(i).getQuantity() + "," + productList.get(i).getPrice() + "\n");
        }
        fw.close();
      }
}
