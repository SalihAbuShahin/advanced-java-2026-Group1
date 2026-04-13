//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TextRectangle r1 = new TextRectangle("a");
        Rectangle r2 = new TextRectangle("b");
        r1.display();
        r2.display();
        f(r1);
        System.out.println(r1 instanceof TextRectangle);
        f(r2);
        System.out.println(r2 instanceof TextRectangle);

        Rectangle r3 = new Rectangle();
        System.out.println(r3 instanceof TextRectangle);
        //f(r3);
        System.out.println(r3.toString());
        String s1 = "Avi AA", s2 = "AA Avi";
        System.out.println(hashCode(s1));
        System.out.println(hashCode(s2));
        Shape s = new Rectangle();
       try{
           Rectangle er = new Rectangle(50,-70,"red");
       }
       catch(Exception e){
           System.out.println(e);
       }


    }

    public static void f(Rectangle r){
        System.out.println(((TextRectangle)r).getText());
    }

    public static int hashCode(String s){
        int h = 0;
        for (int i = 0 ; i<s.length();i++){
            h = 31*h + s.charAt(i);
        }
        return h;
    }
}