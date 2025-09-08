package testICS2602;
import java.util.*;
public class Array2dIntroLec 
{
    public static void main(String[] args) 
    {
        Random rand = new Random();
        int [][]num ={{5,9,12,6},{8,13,10,2},{1,15,0,7}};
        int r,c;
    //a. Write a single statement that sets the element of num in row 0, column 1 to zero
         num[0][1]=0;
    //b. Add element at row 1,column 2 to element at row 2,column 3 and store result at row 2,column 2
         num[2][2]=num[1][2]+num[2][3];

    //c. Write a looping structure that will display the contents of array num (tabular form)
      System.out.println("Elements of array num:");
        for(r=0; r<num.length; r++){
            for(c=0; c<num[r].length; c++)
               System.out.printf("%4d",num[r][c]);
            System.out.println();}
        for(r=0; r<num.length; r++)
          System.out.println("Array num: "+Arrays.toString(num[r]));
//d. Write a program segment that will load array num with new values using random integers(range: 20 – 40)
           System.out.println("Array num(random nos.): "); 
          for(r=0; r<num.length; r++)
            for(c=0; c<num[r].length; c++)
               num[r][c] = 20+rand.nextInt(21);
         for(r=0; r<num.length; r++)
          System.out.println("Array num: "+Arrays.toString(num[r]));

    //e. Write a program segment that will add the contents of array num and display the sum and average
          double sum=0;
          for(r=0; r<num.length; r++)
            for(c=0; c<num[r].length; c++)
                sum+=num[r][c];
             System.out.print("\nsum = "+sum);
             System.out.print("\naverage = "+sum/(num.length*num[0].length));
//f. Write a for loop that will display the elements of the second row of num
         System.out.print("\nSecond row elements: ");
        for(c=0;c<num[0].length; c++)
            System.out.print(num[1][c]+" ");

    //g. Write a for loop that will display the first column elements of num
         System.out.print("\nFirst column elements: ");
         for(r=0; r<num.length; r++)
             System.out.print(num[r][0]+" ");
//h. Write a program segment that totals the elements of the 3rd column of num, it will also compute the average
          for(r=0,sum=0; r<num.length; r++)
              sum+=num[r][2];
          System.out.print("\nsum = "+sum);
          System.out.println("\naverage = "+sum/num.length);
    //i. Write a program segment that exchanges the contents of rows 0 and 2
           for(c=0; c<num[0].length; c++)
           {
               int temp=num[0][c];
               num[0][c]=num[2][c];
               num[2][c]=temp;
           }

        //for(r=0; r<num.length; r++)
          System.out.println("Array num: "+Arrays.deepToString(num));


    System.out.print("\n");
    }
  }