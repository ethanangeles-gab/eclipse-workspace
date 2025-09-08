package testICS2602;


/*
Algorithm:
1. create 3 arrays a,b,c; size is 10
2. load array with data
    for(i=0; i<10;i++)
        a[i]=in.nextInt();
3. copy array a to b
    for(i=0;i<10;i++)
        b[9-i]=a[i];
4. compute the sum of the corresponding elements
    for(i=0;i<10;i++)
        c[i]=a[i]+b[i];
5. display the 3 arrays
*/

import java.util.*;
public class ArrayReverse 
{

    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);
        final int N = 5;
        int[] a,b,c;
        int i,j;
        a=new int[N];
        System.out.print("Enter the elements of array num: ");
        //load your array a
        for(i=0; i<a.length; i++)
            a[i]=in.nextInt();
        
        b=new int[N];   c=new int[N];
        //copy to array b in reverse
        for(i=0,j=N-1; i<a.length; i++,j--) 
            b[j]=a[i];
        //compute sum : c=a+b
        int k;
        for(i=0,j=0,k=0; i<N; i++,j++,k++)
            c[k]=a[i]+b[j];
        //display 3 arrays
        System.out.println("\n    Arr A\tArr B\tArr C");
        for(i=0;i<N ;i++)
            System.out.println("     "+a[i]+"            "+b[i]+"        "+c[i]);
        
            
            
    }
    
}