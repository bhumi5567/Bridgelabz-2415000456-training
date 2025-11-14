import java.util.*;

class Question { String q; public Question(String q){this.q=q;} public String toString(){return q;} }
class Student { String id; public Student(String id){this.id=id;} public String toString(){return id;} }

public class ExamSystem {
    public static void main(String[] args){
        List<Question> questions = new ArrayList<>(List.of(new Question("Q1"), new Question("Q2"), new Question("Q3")));
        Set<String> students = new HashSet<>();
        students.add("S1"); students.add("S2"); students.add("S1");
        Queue<Student> queue = new LinkedList<>(List.of(new Student("S1"), new Student("S2")));
        Stack<Question> stack = new Stack<>();
        stack.addAll(questions);
        while(!queue.isEmpty()) System.out.println("Serving student: " + queue.poll());
        System.out.println("Previous question: " + stack.pop());
    }
}

