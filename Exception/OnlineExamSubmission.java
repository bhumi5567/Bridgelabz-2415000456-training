import java.time.LocalDateTime;

class LateSubmissionException extends Exception { LateSubmissionException(String m){super(m);} }
class InvalidFileFormatException extends Exception { InvalidFileFormatException(String m){super(m);} }

public class OnlineExamSubmission {
    static void submitExam(String fileName, LocalDateTime submissionTime)
            throws LateSubmissionException, InvalidFileFormatException {
        LocalDateTime deadline = LocalDateTime.now();
        if (!fileName.endsWith(".pdf"))
            throw new InvalidFileFormatException("Submission failed: invalid file format.");
        if (submissionTime.isAfter(deadline))
            throw new LateSubmissionException("Submission failed: late submission.");
        System.out.println("Submission successful!");
    }

    public static void main(String[] args) {
        try {
            submitExam("exam.docx", LocalDateTime.now().plusMinutes(5));
        } catch (LateSubmissionException | InvalidFileFormatException e) {
            System.out.println(e.getMessage());
        }
    }
}
