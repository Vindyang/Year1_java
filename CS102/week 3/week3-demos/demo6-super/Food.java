import java.time.*;
import java.time.temporal.*;

public class Food extends Product {
    private LocalDate expiryDate;

    public Food(String name, double price, LocalDate expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }

    public double getPrice() {
        if (ChronoUnit.DAYS.between(expiryDate, LocalDate.now()) <= 2) {
            return 0.8 * super.getPrice();
        }
        return super.getPrice();
    }

    public static void main(String[] args) {
        Food f = new Food("Abalone", 80, LocalDate.of(2025, 2, 7));
        System.out.println(f.getPrice());
    }

    //overriding

    //overloading = u have more than 1 method with the same name

    //overriding
    //
}
