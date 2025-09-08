package JavaIO;

    import java.io.*;
    public class TestCopyBytes
    {
        public static void main(String [] args) throws IOException
        {
            InputStream in = null;
            OutputStream out = null;

            try{
                in = new FileInputStream(args[0]);
                out = new FileOutputStream(args[1]);

                int c;
                // returns -1 if there is no more bytes to read from the stream

                while((c = in.read()) != -1){
                    out.write(c);
                }
            }
            finally{
                // Always close the stream
                if(in != null) {in.close();}
                if(out != null) {out.close();}
            }
        }
    }

