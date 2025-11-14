class Fruit {
    String name;
    Fruit(String name) { this.name = name; }
    public String toString() { return name; }
}

class Apple extends Fruit { Apple() { super("Apple"); } }
class Mango extends Fruit { Mango() { super("Mango"); } }

class FruitBox<T extends Fruit> {
    java.util.List<T> items = new java.util.ArrayList<>();
    void add(T fruit) { items.add(fruit); }
    void display() { for (T f : items) System.out.println(f); }
}

class TestFruitBox {
    public static void main(String[] args) {
        FruitBox<Apple> fb = new FruitBox<>();
        fb.add(new Apple());
        fb.display();
    }
}
