class AccountNotFoundException extends Exception {
    AccountNotFoundException(String msg) { super(msg); }
}

class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) { super(msg); }
}

public class BankTransactionManager {
    static void verifyAccount() throws AccountNotFoundException {
        if (Math.random() > 0.5)
            throw new AccountNotFoundException("Account not found!");
    }

    static void processTransaction() throws InsufficientFundsException {
        if (Math.random() > 0.5)
            throw new InsufficientFundsException("Insufficient funds!");
    }

    // FIX: Declare only the specific exceptions actually thrown
    static void executeTransaction() throws AccountNotFoundException, InsufficientFundsException {
        verifyAccount();
        processTransaction();
        System.out.println("Transaction successful!");
    }

    public static void main(String[] args) {
        try {
            executeTransaction();
        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Transaction complete.");
        }
    }
}
