package JavaIO;
import java.util.Scanner;
public class ScannerExample{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("What is your name?");
        String name = sc.nextLine();
        //System.out.println(name);

        System.out.println("What is your age?");
        int age = sc.nextInt();

        System.out.println("What is your GWA?");
        double gwa = sc.nextDouble();

        System.out.println("Hello " + name + ", next year you will be " + (age + 1) + " years old. \n GWA: " + gwa);

        sc.close();
    }

}
