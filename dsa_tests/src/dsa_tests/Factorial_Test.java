package dsa_tests;

public class Factorial_Test {
    public static void main(String[] args) {
        int number = 7; // Fixed number to calculate the factorial of
        System.out.println("Factorial of " + number + " is: " + factorial(number));
    }

    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}
