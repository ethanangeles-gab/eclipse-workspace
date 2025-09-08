package Bank;

public class BankTest {
        public static void main(String[] args) {
            BankCustomer c1 = new BankCustomer("Cody", "Rhodes");
            BankAccount a1 = new BankAccount (c1,2023);
            BankAccount a2 = new BankAccount (c1,2024);

            a1.display();
            a2.display();
        }
    }


