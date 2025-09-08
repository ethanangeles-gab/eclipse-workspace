package testICS2602;

/* Algo:
 1. get rate and hours worked of employees
    for(i=0;i<5;i++)
        a. rate[i]=in.nextInt();
        b. hrs[i]=in.nextInt();
 2. display results
    for(i=0;i<5;i++)
        display rate[i], hrs [i], rate[i]*hrs[i]
 */

 import  java.util.*;
 public class Array1dSalary 
{
 
    public static void main(String[] args) 
    {
        Scanner in=new Scanner(System.in);
        final int N = 5;
        double[] rate, hrs;
        rate = new double[N];
        hrs = new double[N];
        System.out.println("This program will compute the salary..");
        System.out.println("Enter the rate and number of hours worked by:");
        for(int i = 0; i<N; i++)
        {
            System.out.println("\nEmployee "+(i+1));
            System.out.print("Rate: ");
            rate[i]=in.nextDouble();
            System.out.print("Hours worked: ");
            hrs[i]=in.nextDouble();
            //salary[i]=rate[i]*hrs[i];
           
        }
//display table
        System.out.print("\nEmployee   Rate    Hours    Salary");
        for(int i = 0; i<N; i++)
        {
            System.out.printf("%n  %d\t%6.2f\t   %6.2f\tP%6.2f",(i+1),rate[i],hrs[i],rate[i]*hrs[i]);
               
        }
        System.out.print("\n");
    }
    
}
