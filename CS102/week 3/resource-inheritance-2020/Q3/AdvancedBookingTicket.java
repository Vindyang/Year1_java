public class AdvancedBookingTicket extends Ticket{
    private int numDaysInAdvance;

    public AdvancedBookingTicket(String title, int numDaysInAdvance){
        super(title);
        this.numDaysInAdvance = numDaysInAdvance;
    }

    @Override
    public double calculatePrice(){
        double originalPrice = super.calculatePrice();
        double discount = 0.5 * numDaysInAdvance;

        return Math.max(originalPrice - discount, 0.5 * originalPrice);
    }
}
