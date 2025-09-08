package Array_Median;

import java.util.*;

public class Array1D_Median {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Provide array size: ");
        int size = sc.nextInt();
        Array1D_Median_OOP sorts = new Array1D_Median_OOP(size);
        sorts.provideInputs();
        sorts.selectionAlgo();
        sorts.displayFinalArray();
        sorts.displayArrayMedian();
    }
}

