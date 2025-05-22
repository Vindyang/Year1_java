public class ChequeAccount extends Account {

// Instance variables

    // How mamy bonus withdrawals this account has
    private int bonusWithdrawalsRemaining;

// Instance variables

    // How many bonus withdrawals all cheque accounts get per month
    private static int bonusWithdrawalsPerMonth = 5;

    // How much money an account receives when witdhraw occurs
    private static final double BONUS = 0.5;

// Constructor

    public ChequeAccount(Person owner) {

        // Use the constructor in the superclass (i.e. Account class)
        super(owner);

        // Set number of bonus withdrawals to the maximum amount
        resetBonusWithdrawals();
    }

// Instance methods

    public boolean withdraw(double amount) {

        // Withdraw as per normal from Account class
        boolean result = super.withdraw(amount);

        // If this account still has free withdrawals remaining,
        // then no fee should be charged
        if (bonusWithdrawalsRemaining > 0) {
                
            // Give this customer a bonus for withdrawing
            balance += BONUS;

            // This customer has used up one free withdrawal
            bonusWithdrawalsRemaining--;
        }
        return result;
    }

    public void resetBonusWithdrawals() {
        bonusWithdrawalsRemaining = bonusWithdrawalsPerMonth;
    }
}
