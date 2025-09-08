package dsa_iterative;
import java.util.Stack;

public class TOH4D_Iterative {

    public static void main(String[] args) {
        int n = 4; // Number of disks
        char source = 'A';
        char destination = 'D';
        char auxiliary1 = 'B';
        char auxiliary2 = 'C';
        
        System.out.println("Solution for " + n + " disks:");
        solveTowerOfHanoi(n, source, destination, auxiliary1, auxiliary2);
    }

    public static void solveTowerOfHanoi(int n, char fromRod, char toRod, char auxRod1, char auxRod2) {
        if (n <= 0) {
            System.out.println("Number of disks must be positive.");
            return;
        }

        Stack<Move> stack = new Stack<>();
        stack.push(new Move(n, fromRod, toRod, auxRod1, auxRod2));

        while (!stack.isEmpty()) {
            Move move = stack.pop();
            int numDisks = move.n;
            char from = move.fromRod;
            char to = move.toRod;
            char aux1 = move.auxRod1;
            char aux2 = move.auxRod2;

            if (numDisks == 1) {
                System.out.println("Move disk 1 from rod " + from + " to rod " + to);
            } else if (numDisks == 2) {
                System.out.println("Move disk 1 from rod " + from + " to rod " + aux1);
                System.out.println("Move disk 2 from rod " + from + " to rod " + to);
                System.out.println("Move disk 1 from rod " + aux1 + " to rod " + to);
            } else {
                stack.push(new Move(numDisks - 2, aux2, to, from, aux1));
                stack.push(new Move(2, from, aux1, aux2, to));
                stack.push(new Move(numDisks - 2, aux2, to, from, aux1));
            }
        }
    }

    static class Move {
        int n; // Number of disks
        char fromRod, toRod, auxRod1, auxRod2;

        Move(int n, char fromRod, char toRod, char auxRod1, char auxRod2) {
            this.n = n;
            this.fromRod = fromRod;
            this.toRod = toRod;
            this.auxRod1 = auxRod1;
            this.auxRod2 = auxRod2;
        }
    }
}
