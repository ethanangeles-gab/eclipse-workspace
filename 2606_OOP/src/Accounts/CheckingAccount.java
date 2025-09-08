package Accounts;

public class CheckingAccount implements Account{

    // instance variable/s
    private double balance;

    // Constructor/s
    public CheckingAccount(double amount){
        this.balance = amount;
    }

    // Override methods in the Account Interface
    public void deposit(double amount){
        this.balance += amount;
    }

    public void withdraw(double amount){
        this.balance -= amount;
    }

    public double getBalance(){
        return balance;
    }
    public double interest(double rate){
        return balance * rate;
    };

    // Override toString()
    public String toString(){
        return "The current balance in your savings account is " + getBalance() + " of: " + BANK_NAME;
    }


}
