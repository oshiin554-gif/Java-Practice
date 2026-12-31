public class SplitString{
    public static void main(String[] args) {
         String str = "java Python Html Css";

         //splitting the space 
         String[] language = str.split(" ");

         //traversing through it for printing it into String Array 
         for(String Language : language){
            System.out.println(Language);
         }
    }
}