import java.util.*;

class Movie { String title, genre; public Movie(String t,String g){title=t;genre=g;} public String toString(){return title+"("+genre+")";} }

public class StreamingSystem {
    public static void main(String[] args){
        Stack<Movie> history = new Stack<>();
        List<Movie> all = new ArrayList<>();
        Set<String> genres = new HashSet<>();
        Queue<Movie> upNext = new LinkedList<>();
        upNext.add(new Movie("M1","Action")); upNext.add(new Movie("M2","Drama"));
        while(!upNext.isEmpty()){ Movie m=upNext.poll(); history.push(m); genres.add(m.genre); }
        System.out.println("Watched genres: " + genres);
    }
}
