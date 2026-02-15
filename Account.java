package bankingsystem;

/**
 * Abstract base class for all account types
 */
public abstract class Account {
    private String accountNumber;
    private String accountHolder;
    protected double balance;

    public Account(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    public abstract void withdraw(double amount) throws InvalidTransactionException;

    public double getBalance() {
        return balance;
    }

    public String getAccountDetails() {
        return "Account: " + accountNumber + " | Holder: " + accountHolder + " | Balance: " + balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public abstract double calculateInterest();
}