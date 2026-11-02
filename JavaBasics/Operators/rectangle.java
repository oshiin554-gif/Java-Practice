import java.util.Scanner;
public class rectangle {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length = ");
        int length = sc.nextInt();
        System.out.println("Enter the width = ");
        int width = sc.nextInt();
        int Area_Of_Rectangle = length * width ;
        int Perameter_Of_Rectangle = 2 * (length * width);
        System.out.println(Area_Of_Rectangle);
        System.out.println(Perameter_Of_Rectangle);
         sc.close();

    }
    
}
