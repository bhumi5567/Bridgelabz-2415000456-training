import java.util.*;

class Order {
    int id;
    String details;
    public Order(int id, String details) { this.id = id; this.details = details; }
    public boolean equals(Object o) { return o instanceof Order && ((Order)o).id == this.id; }
    public int hashCode() { return Objects.hash(id); }
    public String toString() { return "Order#" + id + " " + details; }
}

public class ECommerceSystem {
    public static void main(String[] args) {
        List<Order> allOrders = new ArrayList<>();
        allOrders.add(new Order(1, "Shoes"));
        allOrders.add(new Order(2, "Watch"));
        allOrders.add(new Order(1, "Shoes"));
        Set<Order> uniqueOrders = new HashSet<>(allOrders);
        Queue<Order> queue = new LinkedList<>(uniqueOrders);
        Stack<Order> failed = new Stack<>();
        while (!queue.isEmpty()) {
            Order o = queue.poll();
            if (o.id == 2) failed.push(o);
            else System.out.println("Processed: " + o);
        }
        while (!failed.isEmpty()) System.out.println("Reprocessing: " + failed.pop());
    }
}
