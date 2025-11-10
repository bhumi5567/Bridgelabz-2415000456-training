import java.io.IOException;

class InvalidStudentException extends Exception { InvalidStudentException(String m){super(m);} }

public class OnlineExamSystem {
    static void validateStudent(String name) throws InvalidStudentException {
        if (!name.equals("student1")) throw new InvalidStudentException("Invalid student.");
    }

    static void submitExam(String student) throws InvalidStudentException, IOException {
        validateStudent(student);
        if (Math.random() > 0.5) throw new IOException("Network issue during submission.");
        System.out.println("Exam submitted successfully!");
    }

    public static void main(String[] args) {
        try {
            submitExam("student2");
        } catch (InvalidStudentException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Exam submission process completed.");
        }
    }
}
