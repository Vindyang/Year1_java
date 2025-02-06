class AdvancedBookingTicket extends Ticket {
    private int numDaysInAdvance;

    public AdvancedBookingTicket(String title, int numDaysInAdvance) {
        super(title);
        this.numDaysInAdvance = numDaysInAdvance;
    }

    @Override
    public double calculatePrice() {
        double original = super.calculatePrice();
        double totalDiscount = numDaysInAdvance * 0.5;

        return Math.max(original - totalDiscount, 0.5 * original);
    }
}
