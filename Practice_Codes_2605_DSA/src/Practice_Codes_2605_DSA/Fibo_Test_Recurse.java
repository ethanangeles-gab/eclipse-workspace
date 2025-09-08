package Practice_Codes_2605_DSA;

public class Fibo_Test_Recurse {
	public static void main(String[] args) {
            int n = 10; // Number of terms in the Fibonacci sequence
            System.out.println("Fibonacci sequence up to " + n + " terms:");

            for (int i = 0; i < n; i++) {
                System.out.print(fibonacci(i) + " ");
            }
        }

        public static int fibonacci(int n) {
            if (n == 0) return 0;
            if (n == 1) return 1;
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }