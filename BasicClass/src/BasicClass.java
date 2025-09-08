import java.util.Scanner;
public class BasicClass { 
    @SuppressWarnings("resource")
	public static void main(String[] args) {
        Scanner in = new Scanner(System.in); 
        double cs,q1,q2,q3,pe,fe;
        //input
        System.out.println("Enter class standing");
        cs = in.nextDouble();
        System.out.println("Enter quiz 1 score");
        q1 = in.nextDouble();
        System.out.println("Enter quiz 2 score");
        q2 = in.nextDouble();
        System.out.println("Enter quiz 3 score");
        q3 = in.nextDouble();
        System.out.println("Enter prelim exam score");
        pe = in.nextDouble();
        System.out.println("Enter final exam score");
        fe = in.nextDouble();

        //process
        double A = (q1+q2+q3)/3;
        double G = (0.2*cs)+(0.4*A)+(0.2*pe)+(0.2*fe);
        //Display
        System.out.println("Quiz Average = "+A);
        System.out.println("Final Grade = "+G);
    }
}