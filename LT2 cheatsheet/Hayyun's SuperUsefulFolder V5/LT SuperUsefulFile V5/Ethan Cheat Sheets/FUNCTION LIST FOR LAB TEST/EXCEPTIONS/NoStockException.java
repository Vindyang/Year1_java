// thrown by the vendor when there's no stock
// for unchecked
public class NoStockException extends RuntimeException{
    // constructor
    public NoStockException(String msg) {
        super(msg);
    }
}

// Then in the method you want to throw NoStockException
public void purchaseComputer() {
    if (inventory == 0;) {
        throw new NoStockException("No Stock!");
    } else {
        inventory--;
    }
}

// if checked exception, extends Exception
// Also can catch a NoStockException and use it to throw a new Purchasing Exception so it always results in purchase error

