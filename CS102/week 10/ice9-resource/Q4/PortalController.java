// controller class containing the logic for bank transfer
public class PortalController {
	private Bank bank; // store all accounts in the bank
	// constructor

    public PortalController() {
        bank = new Bank();
    }


    // Write your answer below.
    public boolean transfer(String fromnAccNum, String toAccNum, double amount) {
        Account fromAcc = bank.retrieveAmount(fromnAccNum);
        Account toAcc = bank.retrieveAmount(toAccNum);

        double balance = fromAcc.getBalance();
        if ( balance >= amount ) {
            fromAcc.deduct(amount);
            toAcc.add()
        }
    }
}