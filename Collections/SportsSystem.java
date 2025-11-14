import java.util.*;

class Team implements Comparable<Team>{
    String name; int points;
    public Team(String n,int p){name=n;points=p;}
    public int compareTo(Team t){return t.points - this.points;}
    public String toString(){return name+"("+points+")";}
}
class Match { String desc; public Match(String d){desc=d;} public String toString(){return desc;} }
class Result { String res; public Result(String r){res=r;} public String toString(){return res;} }

public class SportsSystem {
    public static void main(String[] args){
        Set<Team> teams = new HashSet<>(Set.of(new Team("A",10),new Team("B",5)));
        Queue<Match> matches = new LinkedList<>(List.of(new Match("A vs B")));
        List<Result> results = new ArrayList<>();
        TreeSet<Team> leaderboard = new TreeSet<>(teams);
        while(!matches.isEmpty()) results.add(new Result(matches.poll().desc + " done"));
        System.out.println("Leaderboard: " + leaderboard);
    }
}

