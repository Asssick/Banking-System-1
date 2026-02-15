package bankingsystem;

/**
 * Fixed Deposit account - no withdrawal allowed before maturity
 */
public class FixedDepositAccount extends Account implements InterestBearing {
    private static final double INTEREST_RATE = 0.07; // 7%
    private int termMonths;

    public FixedDepositAccount(String num, String holder, double bal, int months) {
        super(num, holder, bal);
        this.termMonths = months;
    }

    @Override
    public void withdraw(double amount) throws InvalidTransactionException {
        throw new InvalidTransactionException("Withdrawal not allowed in Fixed Deposit before maturity.");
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
