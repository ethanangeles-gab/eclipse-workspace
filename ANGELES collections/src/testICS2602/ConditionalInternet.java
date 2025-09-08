///Internet problem using switch
package testICS2602;
import java.util.*;
public class ConditionalInternet 
{
    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);
        char ptype;
        double total=0,hrs=0;
        //input
        System.out.print("Enter number of hours: ");
        hrs=in.nextInt();
        System.out.print("Enter the package type(A/B/C): ");
        ptype=in.next().charAt(0);
        ptype=Character.toUpperCase(ptype); //convert to uppercase
//process
        switch(ptype)
        {
        	default: System.out.println("Invalid package type. Goodbye!");
        		System.exit(0);   //will end the program
            case 'A':  if(hrs<30)
                                    total=200;
                             else 
                                     total = 200 + 20*(hrs-30);
                             break;
            case 'B': if(hrs<50)
                                    total=495;
                             else
                                     total = 495 + 10*(hrs-50);
                             break;
            case 'C':  total = 995;
                               break;
        }
       
        //display
        System.out.printf("Total = P%.2f\n",total);
    }
}