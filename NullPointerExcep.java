public class NullPointerExcep {
    public static void main(String[] args) {
        try{
            String v = null;
            System.out.println(v.length()+v);
        }catch (NullPointerException e){
            System.out.println("NullPointerException  " + e.getMessage());
        }finally{
            System.out.println("Code is running after exception");
        }
    }
    
}
