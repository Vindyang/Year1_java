import java.util.*;

public class PortalMenu {
	private PortalController pctrl;

    // constructor
	public PortalMenu(PortalController pctrl) {
		this.pctrl = pctrl;
	}

	// gets account to, account from and amount to transfer from user input and perform transfer
    public void processTransfer(){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your account number");
		String fromAccNum = sc.nextLine();

		System.out.println("Enter account to transfer to");
		String toAccNum = sc.nextLine();

		System.out.println("Enter amount to transfer");
		double amount = sc.nextDouble();

		boolean status = pctrl(fromAccNum, toAccNum, amount);
    }        
}