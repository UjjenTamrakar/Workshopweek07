package Scenario;

public class Main{
    public static void main(String[] args){
        BankAccount b1= new BankAccount(25, "John Doe", 50000.0);
        BankAccount b2= new BankAccount(28, "Bruce Wayne", 100000.0);
        b1.DepositMoney(3000);
        b2.DepositMoney(4000);
        b1.WithDrawMoney(10000);
        b2.WithDrawMoney(5000);
        b1.CurrentBalance();
        b2.CurrentBalance();
        
    }
}
