import java.util.*;

class Parcel implements Comparable<Parcel>{
    String id; int priority;
    public Parcel(String id,int p){this.id=id;this.priority=p;}
    public int compareTo(Parcel o){return o.priority - this.priority;}
    public String toString(){return id+"("+priority+")";}
}

public class CourierSystem {
    public static void main(String[] args){
        PriorityQueue<Parcel> priority = new PriorityQueue<>();
        Set<String> assigned = new HashSet<>();
        List<Parcel> completed = new ArrayList<>();
        Queue<Parcel> normal = new LinkedList<>();
        normal.add(new Parcel("P1",1)); priority.add(new Parcel("P2",5));
        while(!priority.isEmpty()){ Parcel p=priority.poll(); assigned.add(p.id); completed.add(p); }
        System.out.println("Completed: " + completed);
    }
}
