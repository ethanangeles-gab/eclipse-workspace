package JavaIO;

import java.util.Scanner;
public class FormattingExample{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        int num1 = sc.nextInt();

        System.out.println("Enter the second number: ");
        int num2 = sc.nextInt();

        double q = (double) num1/num2;

        System.out.println(q);

        System.out.println("The quotient is " + String.format("%.2f", q));
        System.out.println(String.format("%6.2f",q));
        System.out.printf("%6.2f\n",q);


        sc.close();
    }
}
