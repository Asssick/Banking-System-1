package bankingsystem;

/**
 * Savings account with interest and minimum balance
 */
public class SavingsAccount extends Account implements InterestBearing {
    private static final double INTEREST_RATE = 0.04; // 4%
    private static final double MIN_BALANCE = 100;

    public SavingsAccount(String num, String holder, double bal) {
        super(num, holder, bal);
    }

    @Override
    public void withdraw(double amount) throws InvalidTransactionException {
        if (amount <= 0) throw new InvalidTransactionException("Amount must be positive.");
        if (balance - amount < MIN_BALANCE) {
            throw new InvalidTransactionException("Cannot withdraw. Minimum balance Rs.100 required.");
        }
        balance -= amount;
    }

    @Override
    public double calculateInterest() {
        return balance * INTEREST_RATE;
    }

    @Override
    public void addInterest() throws InvalidTransactionException {
        double interest = calculateInterest();
        deposit(interest);
    }
}