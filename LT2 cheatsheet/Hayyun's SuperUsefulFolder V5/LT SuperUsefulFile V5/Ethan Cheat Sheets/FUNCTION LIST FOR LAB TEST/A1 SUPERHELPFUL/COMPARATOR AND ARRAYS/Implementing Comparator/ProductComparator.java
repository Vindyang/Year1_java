/*
 * Name:
 * Email ID:
 */

import java.util.*;
import java.util.stream.*;
import java.io.*;
 public class ProductComparator implements Comparator<Product>{
    @Override
    public int compare(Product o1, Product o2) {
        return o1.getName().compareTo(o2.getName());
    }
}