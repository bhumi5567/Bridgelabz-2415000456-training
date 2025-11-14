import java.util.*;

class Patient { String name; public Patient(String n){name=n;} public boolean equals(Object o){return o instanceof Patient && ((Patient)o).name.equals(this.name);} public int hashCode(){return Objects.hash(name);} public String toString(){return name;} }

public class HospitalSystem {
    public static void main(String[] args){
        Set<Patient> admitted = new HashSet<>();
        Queue<Patient> queue = new LinkedList<>();
        Stack<Patient> discharged = new Stack<>();
        List<Patient> history = new ArrayList<>();
        queue.add(new Patient("John")); queue.add(new Patient("Mary"));
        while(!queue.isEmpty()){ Patient p=queue.poll(); admitted.add(p); history.add(p); discharged.push(p); }
        System.out.println("Re-admit: " + discharged.pop());
    }
}
