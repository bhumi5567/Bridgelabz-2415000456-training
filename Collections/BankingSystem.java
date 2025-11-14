import java.util.*;

class Transaction { int id; String type; public Transaction(int id,String type){this.id=id;this.type=type;} public String toString(){return "Tx#" + id + " " + type;} }
class Account { int id; public Account(int id){this.id=id;} public boolean equals(Object o){return o instanceof Account && ((Account)o).id==this.id;} public int hashCode(){return Objects.hash(id);} }

public class BankingSystem {
    public static void main(String[] args){
        List<Transaction> all = new ArrayList<>();
        Queue<Transaction> pending = new LinkedList<>();
        Set<Account> accounts = new HashSet<>();
        Stack<Transaction> rollback = new Stack<>();
        accounts.add(new Account(1)); accounts.add(new Account(2));
        pending.add(new Transaction(1,"Deposit")); pending.add(new Transaction(2,"Withdraw"));
        while(!pending.isEmpty()){
            Transaction t = pending.poll();
            all.add(t);
            rollback.push(t);
            System.out.println("Executed: " + t);
        }
        System.out.println("Rolling back: " + rollback.pop());
    }
}
