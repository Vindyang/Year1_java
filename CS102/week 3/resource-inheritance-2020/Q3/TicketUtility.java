import java.util.ArrayList;

class TicketUtility {
    public static double calculateAverageTicketPrice(ArrayList<Ticket> ticketList) {
        if (ticketList == null || ticketList.size() == 0) {
            return 0;
        }

        double totalPrice = 0;
        for (Ticket ticket : ticketList) {
            totalPrice += ticket.calculatePrice();
        }

        return totalPrice / ticketList.size();
    }
}