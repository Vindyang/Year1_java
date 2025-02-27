// the power of finally!
// comment off finally. 

public class Demo {
    // method -> either return a value or generate an error
    // NumberFormatException - unchecked exception (optional)
    public static int doX(String numerator, String denominator) {
        int answer = 0;
        try {
            System.out.print("A");
            int top = Integer.parseInt(numerator);
            int bottom = Integer.parseInt(denominator);
            answer = top/bottom;
            System.out.print("B");
            return answer;
         } catch (NumberFormatException e) {
                return -2;
                //System.out.println("x");
        }  finally {
            System.out.print("C");
            return -1;
        }
       // return answer;
    }

    public static void main(String[] args) {
        try {
            System.out.println(doX("apple", "2"));
        } catch (NumberFormatException e) {
            System.out.print("D");
        }
    }
}
