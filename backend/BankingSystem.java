import java.util.*;

class Account {
    int id;
    String name;
    double balance;

    Account(int id, String name, double balance){
        this.id=id;
        this.name=name;
        this.balance=balance;
    }
}

public class BankingSystem {
    public static void main(String[] args){

        Account a1 = new Account(101,"Ameen",50000);

        a1.balance += 10000;
        a1.balance -= 5000;

        System.out.println("Account Holder: " + a1.name);
        System.out.println("Balance: ₹" + a1.balance);
    }
}
