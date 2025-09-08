package polygon;
import java.util.*;
public class PolygonISB 
{
    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);
        double s,n,r;
        //input
        System.out.println("Enter number of sides: ");
        n = in.nextDouble();
        System.out.println("Enter the length of the side: ");
        s = in.nextDouble();
        System.out.println("Enter the apothem: ");
        r = in.nextDouble();
        //process
        double P = s*n;
        double A = r*P/2;
        //Display
       System.out.println("Perimeter = "+P);
       System.out.println("Area = "+A);


        
    }
    
}
