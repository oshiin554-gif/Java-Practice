public class ReplaceFirstAndAll{
    public static void main(String[] args) {
         String str = " java,     Python,    C++  ";
         String name = "java, java, python";

         //replace space with single space 
         System.out.println(str.replaceAll("\\s+", " "));

         //replace the first word using String method
         System.out.println(name.replaceFirst("java", "c++"));
    }
   
}