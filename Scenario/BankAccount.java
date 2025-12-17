package Scenario;

public class BankAccount{
    int AccNum;
    String HolderName;
    double Balance;
    
    BankAccount(int AccNum, String HolderName, double Balance){
        this.AccNum= AccNum;
        this.HolderName= HolderName;
        this.Balance= Balance;
    }
    void DepositMoney(double Amount){
        Balance+= Amount;
    }
    void WithDrawMoney(double Amount){
        Balance-= Amount;
    }
    void CurrentBalance(){
        System.out.println("Current Balance: " + Balance);
        
    }
    
}
