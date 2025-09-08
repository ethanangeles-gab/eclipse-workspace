package OtherClassFeatures;

public class WrapperClasses {

    //stack and heap memory
    //stack - stored by primitive data types
    //heap - " " objects

    //Boxing and Unboxing (box-in && box-out)

    public static void main(String [] args){
		/*
		int num = 100;
		Integer i = new Integer(num);		//boxing or box-in
		Integer j = new Integer(200);		//boxing or box-in
		int num2 = j.intValue();			//unboxing or box-out

		//Display the value of num2
		System.out.println(i.intValue());
		System.out.println(num2); */

        //Autoboxing/Auto-unboxing starting Java 5 (Deprecated API)

        //Autoboxing
        int n = 100;
        Integer x = n;
        Integer y = 200;
        int n2 = y;

        System.out.println(x);
        System.out.println(n2);

        //Auto-unboxing
        int sum = x + y;
        System.out.println(sum);

    }
}

