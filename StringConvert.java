public class StringConvert {
    public static void main(String[] args) {
        try{
            String a = "ABC";
            int b = Integer.parseInt(a);
            System.out.println(b);
        }catch(NumberFormatException e){
            System.out.println("NumberFormatException  " + e.getMessage()  );
        }
        finally{
            System.out.println("Code is Running after exception");
        }
    }
    
}
