public class ConverValueIntoString{
    public static void main(String[] args) {
         
        int value = 1080;

        String str = String.valueOf(value);
        
        for(int i = 0; i<str.length(); i++){
            System.out.println(str.charAt(i));
        }
    }
}