package AccountsDefault;

public interface AccountDefault {
        public static final String BANK_NAME = "Java Coder's Bank";

        // all methods in an interface are implicitly abstract
        // ex. public abstract void deposit(double amount);

        public void deposit(double amount);

        public void withdraw(double amount);

        public double getBalance();

        public default double addInterestRate(double rate){
            System.out.println("Adding " + rate + " (" + (getBalance()*rate) + ") on balance " + getBalance());
            return getBalance() + (getBalance()* rate);
        }
    }

