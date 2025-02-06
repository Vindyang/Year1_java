/*
 * Precedence & associativity
 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/operators.html
 * 
 */
public class Demo5 {
    public static void main(String[] args) {
        {
            // modulo
            // numerator < denominator
            // System.out.println(2 % 5); // 2

            // numerator of 0
            // System.out.println(0 % 5); // 0

            // denominator of 0
            //RUNTIME ERROR
            // System.out.println(5 % 0); // ArithmeticException: / by zero
        }
        {   // + operator
            // associativity - L to R, R to L
            // int sum = 1 + 2 * 3; // precedence - the priority of the operator
            // System.out.println(sum);

            // int x = 4;
            // int y = 4;
            // int z = 4;
            // x = y = z; // 4,4,4
            // System.out.println(x + " " + y + " " + z);
            
            //<number> + <number> => <number>
            //<primitive> + <string> => <string>
            System.out.println(1 + 2 + "3"); // 3 + "3" = "33"
            System.out.println('1' + 2 + "3");
            System.out.println('1' + "2" + 3); // "12" + 3 => "123" <primitive> + <string>
            System.out.println("1" + 2 + 3); // "1" + 2 => "12" + 3 => "123"

            boolean b = true;
            System.out.println("1" + b);
            //System.out.println(1 + b); //incompatible data type
        }
    }
}
