import java.util.*;

class Package { String id; public Package(String id){this.id=id;} public String toString(){return id;} }

public class WarehouseSystem {
    public static void main(String[] args){
        Queue<Package> pending = new LinkedList<>();
        Set<String> ids = new HashSet<>();
        List<Package> delivered = new ArrayList<>();
        Stack<Package> returned = new Stack<>();
        pending.add(new Package("P1")); pending.add(new Package("P2"));
        while(!pending.isEmpty()){ Package p=pending.poll(); ids.add(p.id); delivered.add(p); }
        returned.push(new Package("P3"));
        System.out.println("Delivered: " + delivered + " Returned: " + returned);
    }
}
