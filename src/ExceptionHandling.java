public class ExceptionHandling {

    public static void main(String[] args) throws Exception  {
        try{f1(5,0);}
        catch (Exception e){
            System.out.println(e);
        }


       f3();

    }

    public static void f1(int a, int b ) throws ArithmeticException{

               f2(2 * a + 1, b);

    }

    public static void f2(int a, int b) throws ArithmeticException {
                double result =  a/b;
                System.out.println(result);


    }

    public static void f3(){
        int [] arr = {1,2,3};

        try{
            System.out.println( arr[10]);
        }
        catch(Exception e){
            System.out.println(e);
           //e.printStackTrace();
        }

        for(int i = 0; i<arr.length;i++)
            System.out.print(arr[i]+" ");
        System.out.println();
    }
}
