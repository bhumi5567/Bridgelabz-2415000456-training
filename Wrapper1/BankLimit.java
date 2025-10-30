
public class BankLimit {
    public static double remainingLimit(Double limit, double withdrawn) {
        if (limit == null) return 0.0;
        return limit - withdrawn;
    }
    public static void main(String[] args) {
        System.out.println(remainingLimit(5000.0, 1500));
        System.out.println(remainingLimit(null, 1000));
    }
}
