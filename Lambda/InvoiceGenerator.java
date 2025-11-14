import java.util.*;


class Invoice {
    String transactionId;
    Invoice(String id) { this.transactionId = id; }
    public String toString() { return "Invoice for " + transactionId; }
}

public class InvoiceGenerator {
    public static void main(String[] args) {
        List<String> transactionIds = Arrays.asList("TX1001", "TX1002", "TX1003");
        List<Invoice> invoices = transactionIds.stream().map(Invoice::new).toList();
        invoices.forEach(System.out::println);
    }
}
