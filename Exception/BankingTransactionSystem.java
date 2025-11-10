import java.util.Random;

class NegativeAmountException extends Exception { NegativeAmountException(String m){super(m);} }
class InsufficientFundsException extends Exception { InsufficientFundsException(String m){super(m);} }
class NetworkFailureException extends Exception { NetworkFailureException(String m){super(m);} }

class Transaction {
    static void perform() throws NegativeAmountException, InsufficientFundsException, NetworkFailureException {
        int r = new Random().nextInt(3);
        if (r == 0) throw new NegativeAmountException("Amount cannot be negative!");
        else if (r == 1) throw new InsufficientFundsException("Insufficient balance!");
        else throw new NetworkFailureException("Network failure occurred!");
    }
}

public class BankingTransactionSystem {
    public static void main(String[] args) {
        try {
            Transaction.perform();
        } catch (NegativeAmountException e) {
            System.out.println(e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        } catch (NetworkFailureException e) {
            System.out.println(e.getMessage());
        }
    }
}
