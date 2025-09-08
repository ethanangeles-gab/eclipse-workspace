package JavaIO;
import java.io.*;
public class ReadFile
{
    public static void main(String [] args) throws IOException
    {
        int ctr = 0;
        File myFile = new File(args[0]);
        System.out.println("Exist: " + myFile.exists());
        System.out.println("File: " + myFile.isFile());
        System.out.println("Directory: " + myFile.isDirectory());

        BufferedReader  br = new BufferedReader(new FileReader(myFile));

        String str;

        while((str = br.readLine()) != null)
        {
            System.out.println(++ctr + ": " + str);

        }

        br.close();
    }
}
