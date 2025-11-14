import java.util.*;

class Player { String name; public Player(String n){this.name=n;} public boolean equals(Object o){return o instanceof Player && ((Player)o).name.equals(this.name);} public int hashCode(){return Objects.hash(name);} public String toString(){return name;} }
class Match { String desc; public Match(String d){this.desc=d;} public String toString(){return desc;} }
class Result { String match; int score; public Result(String m,int s){this.match=m;this.score=s;} public String toString(){return match + ":" + score;} }
class Score implements Comparable<Score>{ String player; int points; public Score(String p,int pts){player=p;points=pts;} public int compareTo(Score s){return s.points - this.points;} public String toString(){return player + "=" + points;} }

public class GamingSystem {
    public static void main(String[] args){
        Set<Player> players = new HashSet<>();
        Queue<Match> matches = new LinkedList<>();
        List<Result> results = new ArrayList<>();
        TreeSet<Score> leaderboard = new TreeSet<>();
        players.add(new Player("A")); players.add(new Player("B"));
        matches.add(new Match("A vs B"));
        while(!matches.isEmpty()){
            Match m = matches.poll();
            results.add(new Result(m.desc, 10));
        }
        leaderboard.add(new Score("A",10));
        leaderboard.add(new Score("B",5));
        System.out.println("Leaderboard: " + leaderboard);
    }
}
