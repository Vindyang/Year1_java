// controller class containing the logic for bank transfer
public class PortalController {
	private Bank bank; // store all accounts in the bank
	// constructor

    public PortalController() {
        bank = new Bank();
    }


    // Write your answer below.
    public boolean transfer(String fromAccNum, String toAccountNum, double amount) {
        Account fromAccount = bank.retrieveAccount(fromAccNum);
        Account toAccount = bank.retrieveAccount(toAccountNum);
        double fromAccBalance = fromAccount.getBalance();

        if (fromAccBalance >= amount) {
            fromAccount.deduct(amount);
            toAccount.add(amount);
            return true;
        }
        return false;
    }
}