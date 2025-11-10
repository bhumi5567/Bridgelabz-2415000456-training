class InvalidRatingException extends Exception { InvalidRatingException(String m){super(m);} }
class EmptyReviewException extends Exception { EmptyReviewException(String m){super(m);} }

public class ProductReviewSystem {
    static void submitReview(int rating, String comment) throws InvalidRatingException, EmptyReviewException {
        if (rating < 1 || rating > 5) throw new InvalidRatingException("Invalid rating value!");
        if (comment == null || comment.trim().isEmpty()) throw new EmptyReviewException("Review cannot be empty!");
        System.out.println("Review submitted successfully!");
    }

    public static void main(String[] args) {
        try {
            submitReview(6, "Great!");
        } catch (InvalidRatingException e) {
            System.out.println(e.getMessage());
        } catch (EmptyReviewException e) {
            System.out.println(e.getMessage());
        }
    }
}
