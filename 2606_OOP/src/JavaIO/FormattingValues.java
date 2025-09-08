package JavaIO;

import java.text.*;
public class FormattingValues{
    public static void main(String [] args){
        String str = "Java!";

        System.out.printf("I love%6s%n", str);   //I love Java!

        int num = 100;

        System.out.printf("Decimal value: %d%n", num);
        System.out.printf("Octal value: %o%n", num);
        System.out.printf("HexaDecimal value: %x%n", num);

        System.out.printf("Ten percent of num: %.2f\n", (num/10.0));
        System.out.printf("Ten percent of num: %.2f%%\n", (num/10.0));

        // importing java.text.DecimalFormat
        double price = 19999.95;
        String df = new DecimalFormat("PhP #,###,###.00").format(price);
        System.out.println(df);

    }
}
/*

%s 			Formats the arguments as a String, usually by calling the toString() method on the object.
%d %o %x 	Formats an integer as decimal, octal, or hexadecimal value.
%f %g 		Formats a floating point value, %g uses scientific nothation.
%n 			Insers the newline character to String or stream.
%% 			Inserts the % character to the String or stream.

*/
