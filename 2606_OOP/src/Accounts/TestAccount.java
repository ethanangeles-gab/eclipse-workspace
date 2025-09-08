package Accounts;

public class TestAccount{
    public static void main(String [] args){
        Account sa = new SavingsAccount(100000);
        Account ca = new CheckingAccount(5000);

        // to deposit 1000
        sa.deposit(1000);  //101000
        ca.deposit(1000);  //6000

        // to withdraw 500
        sa.withdraw(500);  //100500
        ca.withdraw(500);  //5500

        System.out.println(sa);
        System.out.println(ca);

    }
}
