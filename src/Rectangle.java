import java.io.Serializable;

public class Rectangle extends Shape  implements Colorable, Serializable {
    private double width;
    private double length;
    private transient String color;
    private static String title = "Rectangle";//תכונה סטטית לא נשמרת לתוך הקובץ הבינארי


    public Rectangle(double width, double length,String color) {

          try {
              this.setWidth(width);

              this.setLength(length);
              this.color = color;
          }
          catch(IllegalLenth e){
              System.out.println(e);
          }
          catch(Exception e){
              System.out.println(e);
          }


    }
    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    public Rectangle(double size){
        this.width = size;
        this.length = size;
    }

    public Rectangle(){
        width = Math.random()*100 + 1;
        length = Math.random()*100 +1;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) throws IllegalWidth{
        if(width<=0 || width>1000) {
            String msg = width + " is illegal. Valid width (0,100]";
            throw new IllegalWidth(msg);
        }
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) throws IllegalLenth {
        if(length<=0 || length>1000){
            String msg = length + " is illegal. Valid Length (0,100]";
            throw new IllegalLenth(msg);

        }
        this.length = length;
    }

    public void setColor(String color) { this.color = color;}
    public String getColor(){ return this.color;}

    public double computeArea(){ return length*width; }
    public double computeScope() { return 2*(length+width);}
    public void display(){
        System.out.print("[length = " + length + ", width = " + width +", color = " + this.color
               + ", area = " + computeArea() + ", scope =" + computeScope() +"]");

    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "width=" + width +
                ", length=" + length +
                ", color='" + color + '\'' +
                '}';
    }
}
