class InvalidCredentialsException extends Exception {
    InvalidCredentialsException(String msg) { super(msg); }
}

public class LoginSystem {
    static void validate(String user, String pass) throws InvalidCredentialsException {
        if (!user.equals("admin") || !pass.equals("1234"))
            throw new InvalidCredentialsException("Invalid username or password!");
    }

    public static void main(String[] args) {
        try {
            validate("admin", "wrongpass");
        } catch (InvalidCredentialsException e) {
            System.out.println(e.getMessage());
            System.out.println("Please try again.");
        }
    }
}
