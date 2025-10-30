
import java.util.*;
public class StudentMarks {
    public static void main(String[] args) {
        Object[] marks = {"85", 95, Integer.valueOf(88), "null", "abc"};
        ArrayList<Integer> validMarks = new ArrayList<>();
        for (Object m : marks) {
            try {
                if (m == null || m.toString().equalsIgnoreCase("null")) continue;
                validMarks.add(Integer.valueOf(m.toString()));
            } catch (Exception e) {}
        }
        double avg = validMarks.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("Average marks: " + avg);
    }
}
