import java.util.*;

class Product { String name; int stock; public Product(String n,int s){name=n;stock=s;} public String toString(){return name+"("+stock+")";} }

public class InventorySystem {
    public static void main(String[] args){
        Set<String> names = new HashSet<>();
        List<Product> products = new ArrayList<>();
        Queue<Product> restock = new LinkedList<>();
        Stack<Product> recent = new Stack<>();
        products.add(new Product("Milk",2)); products.add(new Product("Bread",5));
        for(Product p:products) names.add(p.name);
        for(Product p:products) if(p.stock<3) restock.add(p);
        while(!restock.isEmpty()){ Product p=restock.poll(); p.stock+=10; recent.push(p); }
        System.out.println("Undo restock: " + recent.pop());
    }
}
