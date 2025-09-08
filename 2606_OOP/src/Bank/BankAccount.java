package Bank;

public class BankAccount {
    BankCustomer customer;
    double balance;

    BankAccount (BankCustomer customer, double balance) {
        this.customer = customer;
        this.balance = balance;
    }

    void display() {
        System.out.println("Customer name: " + customer.firstName + " " + customer.lastName);
        System.out.println("Balance: " + balance);

    }
}

