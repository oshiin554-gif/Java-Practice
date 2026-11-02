import java.util.*;
public class ArgEven {
    static void ISEven(int num){
        if(num%2==0){
            System.out.println("The number is even");
        }
        else{
            System.out.println("This is odd");
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int num  = s.nextInt();
        ISEven(num);
        s.close();
    }
    
}
