import java.util.*;

class Product {
    String name;
    double price;
    double rating;
    double discount;
    Product(String n, double p, double r, double d) {
        name = n; price = p; rating = r; discount = d;
    }
    public String toString() {
        return name + " (Price: " + price + ", Rating: " + rating + ", Discount: " + discount + ")";
    }
}

public class ECommerrce {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 1000, 4.5, 10),
            new Product("Phone", 700, 4.8, 15),
            new Product("Tablet", 400, 4.2, 20)
        );

     Comparator<Product> sortByDiscount = (a, b) -> Double.compare(b.discount, a.discount);

        products.sort(sortByDiscount);
        products.forEach(System.out::println);
    }
}
