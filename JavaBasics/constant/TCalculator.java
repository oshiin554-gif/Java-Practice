import java.util.Scanner;

public class TCalculator {

    public static final double Tax_Rate = 0.20;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ammount = sc.nextInt();

        double Tax = ammount * Tax_Rate;
        System.out.println(Tax);
        sc.close();
    }
}
