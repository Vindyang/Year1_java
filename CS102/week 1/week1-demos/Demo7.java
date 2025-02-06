// Scanner
import java.util.*;

//nextByte
//nextShort
//nextInt
//nextLong
//nextBoolean
//nextFloat
//nextDouble
//nextChar <-- no such method
// next().charAt(0) or nextLine().charAt(0) <-- use this instead
public class Demo7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name:");
        String name = sc.nextLine(); // not a nextLine() will return the next word empty
        System.out.println("name is " + name);
        System.out.println();

        System.out.print("Enter age:");
        int age = sc.nextInt();
        System.out.println("age is " + age);
        System.out.println();

    }    
}
