import java.util.*;

class Student { String name; int marks; public Student(String n,int m){name=n;marks=m;} public boolean equals(Object o){return o instanceof Student && ((Student)o).name.equals(this.name);} public int hashCode(){return Objects.hash(name);} public String toString(){return name+"("+marks+")";} }

public class AdmissionSystem {
    public static void main(String[] args){
        List<Student> applicants = new ArrayList<>(List.of(new Student("A",85),new Student("B",90)));
        Set<Student> shortlisted = new HashSet<>(applicants);
        Queue<Student> interviews = new LinkedList<>(shortlisted);
        TreeSet<Student> merit = new TreeSet<>((a,b)->b.marks - a.marks);
        while(!interviews.isEmpty()) merit.add(interviews.poll());
        System.out.println("Merit List: " + merit);
    }
}
