public class Exceptions{
public static void main(String[] args) {
    try{
        int a =5;
        int[] k={1,2,3,4,5};
        System.out.println(k[10]);
        // System.out.println(a/10);
    }catch(ArithmeticException e){
        System.out.println("ArrayIndexOutOfBoundsException  " + e.getMessage());
    }finally{
        System.out.println("Code is running after exception");
    }
}
}
