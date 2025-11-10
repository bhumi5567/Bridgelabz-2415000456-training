import java.util.*;

class InvalidSeatException extends Exception { InvalidSeatException(String m){super(m);} }
class SeatAlreadyBookedException extends Exception { SeatAlreadyBookedException(String m){super(m);} }

public class MovieTicketBooking {
    static void bookSeat(int seat) throws InvalidSeatException, SeatAlreadyBookedException {
        List<Integer> booked = Arrays.asList(5, 6, 7);
        if (seat < 1 || seat > 10) throw new InvalidSeatException("Invalid seat number.");
        if (booked.contains(seat)) throw new SeatAlreadyBookedException("Seat already booked.");
        System.out.println("Seat booked successfully!");
    }

    public static void main(String[] args) {
        try {
            bookSeat(6);
        } catch (InvalidSeatException | SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
    }
}
