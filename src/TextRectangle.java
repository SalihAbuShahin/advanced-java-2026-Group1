public class TextRectangle extends Rectangle {
    private String text;

    public TextRectangle(double width, double length, String text) {
        super(width, length);
        this.text = text;
    }
    public TextRectangle(double size, String text){
        super(size);
        this.text = text;
    }

    public TextRectangle(String text){
        super();
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void display(){
        super.display();
        System.out.println(":" + text);
    }
}
