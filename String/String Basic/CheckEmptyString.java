public class CheckEmptyString{
    public static void main(String[] args) {
        String str = "";
        String name = "java";

        //checking weather the string is empty 
         boolean result = str.isEmpty();

         //if the string is empty show user a  message
         if(result){
            System.out.println("your string  is empty. ");
         }else{
            System.out.println("your string contain   " + str.length() + " characters" );
         }
    }
}