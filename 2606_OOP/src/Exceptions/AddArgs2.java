package Exceptions;

public class AddArgs2 {
    public static void main(String [] args){
        try{
            int sum = 0;
            for(int i = 0; i < args.length; i++){
                sum += Integer.parseInt(args[i]);
            }
            System.out.println("Sum: " + sum);
        }
        catch(NumberFormatException nfe){
            System.err.println("One of the values is not an integer.");
            //System.out.println("Some values canot be parse using parseInt().");
        }
    }
}

