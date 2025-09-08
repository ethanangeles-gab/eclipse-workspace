package JavaIO;

import java.io.*;
public class WriteFile
{
    public static void main(String [] args) throws IOException
    {
        File myFile = new File(args[0]);
        //PrintWriter pw = new PrintWriter(new FileWriter(myFile));
        PrintWriter pw = new PrintWriter(new FileWriter(myFile, true));
        BufferedReader  br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter values and press ^z or ^d to end");

        String str;

        while((str = br.readLine()) != null)
        {
            pw.println(str);
        }

        br.close();
        pw.close();
    }
}

// ^z is null in Command.com
// ^d is null in Terminal - Unix window