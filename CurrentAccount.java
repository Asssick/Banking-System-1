package bankingsystem;

/**
 * Current account with overdraft facility
 */
public class CurrentAccount extends Account implements Transaction {
    private static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(String num, String holder, double bal) {
        super(num, holder, bal);
    }

    @Override
    public void withdraw(double amount) throws InvalidTransactionException {
        if (amount <= 0) throw new InvalidTransactionException("Amount must be positive.");
        if (balance - amount < -OVERDRAFT_LIMIT) {
            throw new InvalidTransactionException("Overdraft limit exceeded.");
        }
        balance -= amount;
    }

    @Override
    public double calculateInterest() {
        return 0; // No interest
    }

    @Override
    public void performTransaction(double amount) throws InvalidTransactionException {
        deposit(amount); // Example usage of interface
    }
}