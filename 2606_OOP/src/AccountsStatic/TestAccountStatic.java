package AccountsStatic;

public class TestAccountStatic {
    public static void main(String [] args){
        AccountStatic sa = new SavingsAccountStatic(100000);
        AccountStatic ca = new CheckingAccountStatic(5000);

        // to deposit 1000
        sa.deposit(1000);
        ca.deposit(1000);

        // to withdraw 500
        sa.withdraw(500);
        ca.withdraw(500);

        System.out.println(sa);
        System.out.println(ca);

        // Calling default interface method
        System.out.println("New Current Balance: " + sa.addInterestRate(0.10));
        System.out.println("New Current Balance: " + sa.addInterestRate(0.15));

        // Calling static interface method
        AccountStatic.displayBankName();

    }
}

