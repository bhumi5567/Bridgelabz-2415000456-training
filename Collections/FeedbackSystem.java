import java.util.*;

public class FeedbackSystem {
    public static void main(String[] args){
        List<String> feedbacks = new ArrayList<>(List.of("Good","Bad","Good"));
        Set<String> unique = new HashSet<>(feedbacks);
        Queue<String> queue = new LinkedList<>(unique);
        Stack<String> recent = new Stack<>();
        while(!queue.isEmpty()){ String f=queue.poll(); recent.push(f); }
        System.out.println("Recent feedbacks: " + recent);
    }
}
