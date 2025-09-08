package Array_Median;

import java.util.*;

public class Array1D_Median_OOP {

    private int[] a;

        public Array1D_Median_OOP(int size) {
            a = new int[size];
        }

        public void provideInputs() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Provide inputs:");
            for (int i = 0; i < a.length; i++) {
                a[i] = sc.nextInt();
            }
        }

        public void selectionAlgo() {
            for (int i = 0; i < a.length - 1; i++) {
                int minIdx = i;
                for (int j = i + 1; j < a.length; j++) {
                    if (a[j] < a[minIdx]) {
                        minIdx = j;
                    }
                }
                int temp = a[i];
                a[i] = a[minIdx];
                a[minIdx] = temp;
            }
        }

        public void displayFinalArray() {
            System.out.println("Arranging the array:");
            for (int num : a) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

        public void displayArrayMedian() {
            int x = a.length;
            if (x % 2 == 1) {
                System.out.println("Middle value or median is: " + a[x/2]);
            }
            else {
                int mid = (a[x / 2-1] + a[x/2]) / 2;
                System.out.println("Middle value or median is: " + mid);
            }
        }

    }

