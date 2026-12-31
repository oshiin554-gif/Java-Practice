public class ReplaceMethod{
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("ABCDEFGHIJ");
        
        //replacing the value from specific indexes 
        System.out.println(sb.replace(2, 10, "XYZ"));
    }
}