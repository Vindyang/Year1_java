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

		System.out.print("Enter your account number >");
		String fromAccNum = sc.nextLine();

		System.out.print("Enter account to transfer to >");
		String toAccountNum = sc.nextLine();

		System.out.print("Enter amount to transfer >");
		double amount = sc.nextDouble();

		
		boolean status = pctrl.transfer(fromAccNum, toAccountNum, amount);
			
		if (status) {
			System.out.println(amount + " is transferred from " + fromAccNum + " to " + toAccountNum);
		} else if (!status) {
			System.out.println(fromAccNum + " has insufficient funds for transfer");
		}
    }        
}