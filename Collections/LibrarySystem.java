import java.util.*;

class Book { String title; public Book(String t){title=t;} public String toString(){return title;} }

public class LibrarySystem {
    public static void main(String[] args){
        List<Book> books = new ArrayList<>(List.of(new Book("A"),new Book("B")));
        Set<String> members = new HashSet<>();
        Queue<Book> issueQueue = new LinkedList<>();
        Stack<Book> returned = new Stack<>();
        members.add("M1"); members.add("M2");
        issueQueue.add(books.get(0));
        returned.push(new Book("B"));
        System.out.println("Re-issue: " + returned.pop());
    }
}
