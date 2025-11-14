import java.util.*;

class RideRequest implements Comparable<RideRequest>{
    int id, priority;
    public RideRequest(int id,int priority){this.id=id;this.priority=priority;}
    public int compareTo(RideRequest r){return r.priority - this.priority;}
    public String toString(){return "Request#" + id;}
}
class Driver { int id; public Driver(int id){this.id=id;} public boolean equals(Object o){return o instanceof Driver && ((Driver)o).id==this.id;} public int hashCode(){return Objects.hash(id);} }
class Ride { int id; public Ride(int id){this.id=id;} }

public class RideSharingSystem {
    public static void main(String[] args){
        Queue<RideRequest> pending = new LinkedList<>();
        PriorityQueue<RideRequest> priorityQueue = new PriorityQueue<>();
        Set<Driver> drivers = new HashSet<>();
        List<Ride> completed = new ArrayList<>();
        drivers.add(new Driver(1)); drivers.add(new Driver(2));
        pending.add(new RideRequest(1,2)); pending.add(new RideRequest(2,5));
        priorityQueue.addAll(pending);
        while(!priorityQueue.isEmpty() && !drivers.isEmpty()){
            RideRequest req = priorityQueue.poll();
            Driver d = drivers.iterator().next();
            drivers.remove(d);
            completed.add(new Ride(req.id));
            System.out.println("Assigned driver " + d.id + " to " + req);
            drivers.add(d);
        }
    }
}
