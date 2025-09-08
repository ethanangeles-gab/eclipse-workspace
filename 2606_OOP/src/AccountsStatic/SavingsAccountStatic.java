package AccountsStatic;

public class SavingsAccountStatic implements AccountStatic {
    // instabce variable/s
    private double balance;

    // Constructor/s
    public SavingsAccountStatic(double amount){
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

    // Override toString()
    public String toString(){
        return "The current balance in your savings account is " + getBalance() + " of: " + BANK_NAME;
    }


}


