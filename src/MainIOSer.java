import java.io.*;

public class MainIOSer {
    public static void main(String[] args) {
        Rectangle [] r = new Rectangle[3];
        r[0] = new Rectangle(5.1,3.2,"red");
        r[1] = new Rectangle(4.9,8.9,"Blue");
        r[2] = new Rectangle(2.5,3.1,"Black");
        ObjectOutputStream out = null;
        try{
            out = new ObjectOutputStream( new FileOutputStream("rectangleArr.ser"));
            out.writeObject(r);
        }
        catch(IOException e){
            e.printStackTrace();
        }
        finally {
            if(out!=null)
                try {
                    out.close();
                }
            catch(IOException e2){
                    e2.printStackTrace();
            }
        }
        Rectangle [] r2 = null;
        ObjectInputStream input = null;
        try{
            input = new ObjectInputStream(new FileInputStream("rectangleArr.ser"));
            r2 = (Rectangle []) input.readObject();
        }
        catch (IOException e1){
            e1.printStackTrace();
        }
        catch(ClassNotFoundException e2){
            e2.printStackTrace();
        }
        finally{
            if(input != null){
                try{
                    input.close();
                }
                catch (IOException e3){
                    e3.printStackTrace();
                }
            }
        }
        for(Rectangle rec :r){
            System.out.println(rec);
        }

        for(Rectangle rec :r2){
            System.out.println(rec);

        }




    }
}
