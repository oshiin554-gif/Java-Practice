 public class CapacityOrStringConversion{
    public static void main(String[] args) {

        //cehcking capacity
        StringBuilder sb = new StringBuilder(5);
        
        //cheking the capacity 
        System.out.println(sb.capacity());

        //putting String and then checking the capacity 
        sb.append("java");
        System.out.println(sb.capacity());

        //Convert the StringBuilder into String
        StringBuilder str1 = new StringBuilder("java");

        //converting to string through the method
        String str = str1.toString();
        System.out.println(str);
    }
 }