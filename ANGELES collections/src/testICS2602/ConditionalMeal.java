/**Meal problem switch
 * 
 */
package testICS2602;
import java.util.*;

public class ConditionalMeal {
    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);
        char mc,sc;
        int n;
        double cost=0;
        System.out.println("This program will compute the cost of...");
        System.out.print("Enter the meal code(A/B/C): ");
        mc=in.next().charAt(0);
        mc=Character.toLowerCase(mc); 
        if(!(mc=='a'||mc=='b'||mc=='c'))
        {
            System.out.println("Invalid meal code, the program will now end!");
            System.exit(0);
        }
        System.out.print("Enter meal size(R/U): ");
        sc=in.next().charAt(0);
        sc=Character.toUpperCase(sc);
        if(!(sc=='R'||sc=='U'))
        {
            System.out.println("Invalid size code, the program will now end!");
            System.exit(0);
        }
        System.out.print("Enter the number of orders : ");
        n=in.nextInt();
        //compute bill
        switch(mc)
        {
        	case'a': switch(sc)
        		{
        			case 'R':cost=78.75; break;
        			case 'U':cost=102.5; break;
        		}
        		break;
        	case'b': switch(sc)
        		{
        			case 'R':cost=68.75; break;
        			case 'U':cost=85.7; break;
        		}
        		break;
        	case'c': switch(sc)
    			{
    				case 'R':cost=70.25; break;
    				case 'U':cost=95.6; break;
    			}
    		break;
        }
        cost*=n;  
        System.out.printf("Gross Cost = P%.2f%n",cost);
        if(n>5)
            cost*=.88;
        cost*=1.1;
        System.out.printf("Total Cost = P%.2f%n",cost);
   
    }
    
    }
