public class FileNotFoundExep {
    public static void main(String[] args) {
        try{
            java.io.FileInputStream file = new java.io.FileInputStream("E://file.txt");
        }catch (java.io.FileNotFoundException e){
            System.out.println("FileNotFoundException  " + e.getMessage());
        }finally{
            System.out.println("Code is running after exception");
        }
    }
    
}
