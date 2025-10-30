
public class GameScoreboard {
    public static void main(String[] args) {
        Integer[] scores = {10, null, 20, 30, null, 15};
        int nullCount = 0, total = 0;
        for (Integer score : scores) {
            if (score == null) nullCount++;
            else total += score;
        }
        System.out.println("Players not played: " + nullCount);
        System.out.println("Total valid scores: " + total);
    }
}
