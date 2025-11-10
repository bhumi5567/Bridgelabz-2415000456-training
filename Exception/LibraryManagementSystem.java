class BookNotAvailableException extends Exception { BookNotAvailableException(String m){super(m);} }
class InvalidReturnException extends Exception { InvalidReturnException(String m){super(m);} }
class UserLimitExceededException extends Exception { UserLimitExceededException(String m){super(m);} }

public class LibraryManagementSystem {
    static void borrowBook(int count) throws BookNotAvailableException, UserLimitExceededException {
        if (count > 5) throw new UserLimitExceededException("User limit exceeded!");
        throw new BookNotAvailableException("Book currently not available!");
    }

    public static void main(String[] args) {
        try {
            borrowBook(6);
        } catch (BookNotAvailableException | UserLimitExceededException e) {
            System.out.println(e.getMessage());
        }
    }
}

