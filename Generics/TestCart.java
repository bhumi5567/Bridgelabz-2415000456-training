class Cart<T> {
    java.util.List<T> items = new java.util.ArrayList<>();
    void addItem(T item) { items.add(item); }
    void removeItem(T item) { items.remove(item); }
    void displayItems() { for (T i : items) System.out.println(i); }
}

class Electronics { public String toString() { return "Electronics"; } }
class Clothing { public String toString() { return "Clothing"; } }

class TestCart {
    public static void main(String[] args) {
        Cart<Electronics> eCart = new Cart<>();
        eCart.addItem(new Electronics());
        eCart.displayItems();

        Cart<Clothing> cCart = new Cart<>();
        cCart.addItem(new Clothing());
        cCart.displayItems();
    }
}
