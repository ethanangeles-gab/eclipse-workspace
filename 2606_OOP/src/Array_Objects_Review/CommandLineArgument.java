package Array_Objects_Review;

public class CommandLineArgument {
    public static void main(String[] args) {
        /*for (String e : args)
            System.out.println(e);*/

        int sum=0;
        for (String e : args)
            sum += Integer.parseInt(e);

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + ((double)sum/args.length));
    }
}

