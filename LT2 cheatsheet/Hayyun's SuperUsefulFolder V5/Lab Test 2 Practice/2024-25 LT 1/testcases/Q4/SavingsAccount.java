public class SavingsAccount extends Account {

// Static variables

    // How much interest a savings account earns,
    // every time interest is given, e.g. 0.05 implies 5%
    protected static double interestRate = 0.10;

// Constructor

    public SavingsAccount(Person owner) {

        // Use the constructor in the superclass (i.e. Account class)
        super(owner);
    }

// Instance methods

    // We need to write this method again, even though the code is exactly
    // the same as in the superclass, because we need to use interestRate
    // in this SavingsAccount class, not the interestRate in the Account
    // class
    @Override
    public void addInterest() {
        balance *= 1 + interestRate;
    }
}
