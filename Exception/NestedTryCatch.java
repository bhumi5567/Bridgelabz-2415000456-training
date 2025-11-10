public class NestedTryCatch {
    static void methodA() {
        try {
            methodB();
        } catch (Exception e) {
            System.out.println("Caught in methodA: " + e.getMessage());
        }
    }

    static void methodB() {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Handled NumberFormatException in methodB");
        }
        throw new NullPointerException("Null pointer occurred");
    }

    public static void main(String[] args) {
        methodA();
    }
}

