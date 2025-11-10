import java.util.Random;

class OutOfStockException extends Exception { OutOfStockException(String m){super(m);} }
class PaymentFailedException extends Exception { PaymentFailedException(String m){super(m);} }

public class OnlineOrderProcessing {
    static void placeOrder() throws OutOfStockException, PaymentFailedException {
        int r = new Random().nextInt(2);
        if (r == 0) throw new OutOfStockException("Product is out of stock!");
        else throw new PaymentFailedException("Payment failed during processing!");
    }

    public static void main(String[] args) {
        try {
            placeOrder();
        } catch (OutOfStockException | PaymentFailedException e) {
            System.out.println(e.getMessage());
        }
    }
}
