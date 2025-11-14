class Product {
    double price;
    Product(double price) { this.price = price; }
    double getPrice() { return price; }
}

class Mobile extends Product { Mobile(double p) { super(p); } }
class Laptop extends Product { Laptop(double p) { super(p); } }

class PriceUtil {
    public static double calculateTotal(java.util.List<? extends Product> items) {
        double total = 0;
        for (Product p : items) total += p.getPrice();
        return total;
    }

    public static void main(String[] args) {
        java.util.List<Mobile> m = java.util.Arrays.asList(new Mobile(20000), new Mobile(15000));
        java.util.List<Laptop> l = java.util.Arrays.asList(new Laptop(60000));
        System.out.println(calculateTotal(m));
        System.out.println(calculateTotal(l));
    }
}
