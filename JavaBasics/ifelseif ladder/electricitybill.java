import java.util.Scanner;
public class electricitybill {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the units");
        int unit = sc. nextInt();
        if(unit<= 100){
            System.out.println("you don't have to pay the bill");
        }
        else if (unit >= 300){
            System.out.println("you havve to pay 600-/Rs");
        }
        else if (unit >= 500){
            System.out.println("you have to pay 1000-/Rs");
        }
        else{
            System.out.println("If it's more than 500 you have to pay 2000");
        }
        sc.close();
    }
}
