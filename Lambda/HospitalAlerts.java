import java.util.*;
import java.util.function.Predicate;

class Alert {
    String type;
    Alert(String t) { type = t; }
    public String toString() { return type; }
}

public class HospitalAlerts {
    public static void main(String[] args) {
        List<Alert> alerts = Arrays.asList(
            new Alert("Emergency"),
            new Alert("Routine Check"),
            new Alert("Critical")
        );

        Predicate<Alert> criticalFilter = a -> a.type.equals("Critical");

        alerts.stream().filter(criticalFilter).forEach(System.out::println);
    }
}
