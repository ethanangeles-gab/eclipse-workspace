package dsa_iterative;

import java.util.Stack;

public class Tower_of_Hanoi_Iterative {
	    public static void main(String[] args) {
	        int n = 3; // Number of disks
	        System.out.println("Solution for " + n + " disks:");
	        solveTowerOfHanoi(n, 'A', 'C', 'B'); // A: source, C: destination, B: auxiliary
	    }

	    public static void solveTowerOfHanoi(int n, char fromRod, char toRod, char auxRod) {
	        // Total number of moves required
	        int totalMoves = (int) Math.pow(2, n) - 1;

	        // Stack to keep track of moves
	        Stack<Move> stack = new Stack<>();
	        stack.push(new Move(n, fromRod, toRod, auxRod));

	        while (!stack.isEmpty()) {
	            Move move = stack.pop();

	            if (move.n == 1) {
	                System.out.println("Move disk 1 from rod " + move.fromRod + " to rod " + move.toRod);
	            } else {
	                // Push the steps in reverse order of execution
	                stack.push(new Move(move.n - 1, move.auxRod, move.toRod, move.fromRod));
	                stack.push(new Move(1, move.fromRod, move.toRod, move.auxRod));
	                stack.push(new Move(move.n - 1, move.fromRod, move.auxRod, move.toRod));
	            }
	        }
	    }

	    static class Move {
	        int n; // Number of disks
	        char fromRod, toRod, auxRod;

	        Move(int n, char fromRod, char toRod, char auxRod) {
	            this.n = n;
	            this.fromRod = fromRod;
	            this.toRod = toRod;
	            this.auxRod = auxRod;
	        }
	    }
	}