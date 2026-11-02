import java.util.Scanner;
public class leapyear {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a year:");
        int year = sc.nextInt();
        if(year % 400 == 0){
            System.out.println("this is a leap year");
        }
        else{
            System.out.println("this is normal year");
        }   
        sc.close();
     }
    
}
