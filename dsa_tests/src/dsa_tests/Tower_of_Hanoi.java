package dsa_tests;

public class Tower_of_Hanoi {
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
            return;
        }
        
        if (n == 1) {
            System.out.println("Move disk 1 from rod " + fromRod + " to rod " + toRod);
            return;
        }

        // Step 1: Move n-2 disks from fromRod to auxRod2 using auxRod1
        solveTowerOfHanoi(n - 2, fromRod, auxRod2, toRod, auxRod1);

        // Step 2: Move the remaining 2 disks to the destination rod
        System.out.println("Move disk " + (n - 1) + " from rod " + fromRod + " to rod " + auxRod1);
        System.out.println("Move disk " + n + " from rod " + fromRod + " to rod " + toRod);
        System.out.println("Move disk " + (n - 1) + " from rod " + auxRod1 + " to rod " + toRod);

        // Step 3: Move the n-2 disks from auxRod2 to toRod using auxRod1
        solveTowerOfHanoi(n - 2, auxRod2, toRod, fromRod, auxRod1);
    }
}

