package bankingsystem;

/**
 * Custom exception for invalid banking transactions
 */
public class InvalidTransactionException extends Exception {
    public InvalidTransactionException(String message) {
        super(message);
    }
}