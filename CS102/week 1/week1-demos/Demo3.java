/*** byte short int long float double chat boolean
 * Describe the primitive data types
 * byte     8 bits  (                        -128 to                       127)
 * short    16 bits (                     -32,768 to                    32,767)
 * int      32 bits (              -2,147,483,648 to             2,147,483,647)
 * long     64 bits (- 9, 223,372,036,854,780,000 to 9,223,372,036,854,780,000)
 * 
 * float    32 bits ( 1.4E-45 to           3.4028235E+38)
 * double   64 bits (4.9E-324 to 1.7976931348623157E+308)
 * 
 * boolean  true, false
 * char     16 bits (0 to 65,535)
 * 
 */

public class Demo3 {
    public static void main(String[] args) {
        // <type> <name>;
        // <type> <name> = <value>;        
        //int x; //uninitialized variable
        
        int x = 3;
        System.out.println(x);
        
        // examples of char declaration
        char c = 'A'; // 'A' -> char, 'a' -> String
        
        //COMPILE ERROR
        //char ch = 'ab';
        //char ch1 = 'bc';

        // examples of boolean declaration
        //boolean b = 213; wrong type for boolean
        boolean b = true; //false
        
    }
}
