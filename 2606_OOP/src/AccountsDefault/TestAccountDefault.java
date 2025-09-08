package AccountsDefault;

public class TestAccountDefault {
    public static void main(String[] args){
    AccountDefault sa = new SavingsAccountDefault(100000);
    AccountDefault ca = new CheckingAccountDefault(5000);

    // to deposit 1000
		sa.deposit(1000);
		ca.deposit(1000);

    // to withdraw 500
		sa.withdraw(500);
		ca.withdraw(500);

		System.out.println(sa);
		System.out.println(ca);

		System.out.println("New Current Balance: " + sa.addInterestRate(0.10));
		System.out.println("New Current Balance: " + sa.addInterestRate(0.15));

    }
}

