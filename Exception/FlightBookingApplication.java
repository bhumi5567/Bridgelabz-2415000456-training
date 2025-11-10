class SeatUnavailableException extends Exception {
    SeatUnavailableException(String msg) { super(msg); }
}

class PaymentFailedException extends Exception {
    PaymentFailedException(String msg) { super(msg); }
}

public class FlightBookingApplication {
    static void checkSeatAvailability() throws SeatUnavailableException {
        if (Math.random() > 0.5)
            throw new SeatUnavailableException("No seats available!");
    }

    static void processPayment() throws PaymentFailedException {
        if (Math.random() > 0.5)
            throw new PaymentFailedException("Payment processing failed!");
    }

    // FIX: only declare specific exceptions
    static void bookTicket() throws SeatUnavailableException, PaymentFailedException {
        checkSeatAvailability();
        processPayment();
        System.out.println("Flight ticket booked successfully!");
    }

    public static void main(String[] args) {
        try {
            bookTicket();
        } catch (SeatUnavailableException e) {
            System.out.println(e.getMessage());
        } catch (PaymentFailedException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Thank you for booking with us!");
        }
    }
}
