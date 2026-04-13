import java.io.*;
import java.util.Scanner;

public class MainIO {
    public static void main(String[] args) {
        PrintWriter out = null;
        try{
            out = new PrintWriter("output_file.txt");
            out.println(32.56);
            Rectangle r = new Rectangle(5.1,7.8);
            out.println(r);
            out.println("The end of the file");
        }
        catch(IOException e){
            e.printStackTrace();
            System.out.println(e);
        }
        finally{
            if(out!=null)
                out.close();

        }

        String fileName = "output_file.txt";
        Scanner in = null;
        int i = 1;
        try{
            in = new Scanner(new  File (fileName));
            while(in.hasNextLine()) {
                System.out.println("Line " +i +": "+ in.nextLine());
                i++;
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
        finally {
            if(in != null)
                in.close();
        }



    }
}
