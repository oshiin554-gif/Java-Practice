import java.util.*;
public class IsEVen {
    public static boolean Iseven(int num){ 
      if (num %2 != 0 ){
           return false;
        }
           return true;
          
   }
   public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       if(Iseven (n)){
         System.out.println("The num is even.");
       }
       else{
         System.out.println("This no. is odd.");
       }
        Iseven(n);
        System.out.println(Iseven(n));
          sc.close();
      
    

   }
}
