/**
 * Type promotion and typecasting
 * byte -> short -> char -> int -> long -> float -> double
 */
public class Demo4 {
    public static void main(String[] args) {
        // variables must be initialized before use
        {
            // int x;
            // int y = x; //COMPILE ERROR
        }

        // bigger type cannot be assigned to a smaller type
        {
            // byte b = 1;
            // short s = 3;
            //COMPILE ERROR FROM DATA OVERFLOW
            //b = s;
            //possible
            //s = b; 
            byte a = 1;
            byte b = 2; //127
            short s = 3;
            // byte c = a + b; // <op> + <op> error because of type promotion
            //the type promotion to int only happens if the value is lower than int
            byte c = (byte)(a + b); // typecasting
            System.out.println(c);

        }
        {   // default type - int, double
            short x = 2;
            short y = 3;
            //long z = 12345678900L; //L is used to specify long
            float d = 12.3F; //F is used to specify float

        }

        // shorthand notation
        {
            int x = 2;
            int y = 3;
            int z = 4;
            x = x + 1; // x += 1;
            y = y - 2; // y -= 2;
            z = z / 3; // z /= 3;
            z = z * 3; // z *= 3;
            
        }
    }
}
