public class SmooException extends RuntimeException { }

public class Test {
    public static void main(String[] args) {
        System.out.println("A");
        try {
            traceCode();
            System.out.println("B");
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("C");
        } catch (NullPointerException e) {
            System.out.println("D");
        } catch (SmooException e) {
            System.out.println("E");
        } catch (RuntimeException e) {
            e.printStackTrace();
            System.out.println("F");
        } catch (Throwable e) {
            System.out.println("G");
        } finally {
            System.out.println("H");
        }
        System.out.println("I");
    }

    public static void traceCode() {
        try {
            String name = null;
            name.substring(4, 10);
        } catch (NullPointerException e) {
            RuntimeException ex = new SmooException();
            System.out.println("I");
            throw ex;
        } finally {
            System.out.println("J");
        }
        System.out.println("K");
    }
}