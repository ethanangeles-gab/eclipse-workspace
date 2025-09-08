package Accounts;

public interface Account {
        public static final String BANK_NAME = "Java Coder's Bank";

        // all methods in an interface are implicitly abstract
        // ex. public abstract void deposit(double amount);

        public void deposit(double amount);

        public void withdraw(double amount);

        public double getBalance();

        public double interest(double rate);
    }
