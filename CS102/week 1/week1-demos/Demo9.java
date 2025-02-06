// https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
public class Demo9 {
    public static void main(String[] args) {
        {
            //<datatype>.parse<datatype>
            // string to <primitive>
            String s1 = "true";
            String s2 = "123";
            System.out.println(Integer.parseInt(s2));
        }
        {   // <primitive> to string>
            int x = 123;
            boolean b = true;
            System.out.println(String.valueOf(x));
            System.out.println("" + x);
        }


    }
}
