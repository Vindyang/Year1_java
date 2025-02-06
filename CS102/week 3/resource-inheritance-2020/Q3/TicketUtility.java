import java.util.ArrayList;

public class TicketUtility {
    
    public static double calculateAverageTicketPrice(ArrayList<Ticket> tickets){
        if (tickets == null || tickets.size() == 0){  
            return 0;
        }

        double total = 0;
        for (Ticket t : tickets){
            total += t.calculatePrice();
        }

        return total / tickets.size();
    }
}
