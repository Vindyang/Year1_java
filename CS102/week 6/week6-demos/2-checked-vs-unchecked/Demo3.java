// what is the possible exception thrown by doX & doY?
// (negative values generate the exception at runtime)
// Is the exception checked or unchecked?
import gamma.delta.*;

public class Demo3 {
    public static void main(String[] args) throws BetaException {
        //BetaException - checked
        // try {
        Mystery.doX(1);
        Mystery.doY(3);
        // } catch (BetaException e) {
        //     System.out.println("Caught BetaException");
        // }
    }
}
