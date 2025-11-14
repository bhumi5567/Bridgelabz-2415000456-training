import java.util.*;

class Booking implements Comparable<Booking>{
    String user; boolean vip; public Booking(String u,boolean v){user=u;vip=v;}
    public int compareTo(Booking b){return Boolean.compare(b.vip,this.vip);}
    public String toString(){return user+(vip?"(VIP)":"");}
}

public class EventSystem {
    public static void main(String[] args){
        List<Booking> confirmed = new ArrayList<>();
        Set<String> users = new HashSet<>();
        Queue<Booking> queue = new LinkedList<>();
        PriorityQueue<Booking> vipQueue = new PriorityQueue<>();
        users.add("U1"); users.add("U2");
        queue.add(new Booking("U1",false)); queue.add(new Booking("U2",true));
        vipQueue.addAll(queue);
        while(!vipQueue.isEmpty()) confirmed.add(vipQueue.poll());
        System.out.println("Confirmed: " + confirmed);
    }
}
