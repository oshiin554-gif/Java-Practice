import java.util.Scanner;
public class Traffic {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Signal color : ");
         String signal = sc.next().toLowerCase();
         switch (signal){
            case "r":
                 System.out.println("Wait, The signal is red");
                 break;
            case "y" : 
               System.out.println("Get ready, The signal is yellow now. ");
               break;
            case "g" :
                System.out.println("Go, The signal is green now ");       
         }
     sc.close();


    }
    
}
