import java.util.Scanner;

public class AreaOfCircle {
    final static double PI = 3.14159;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of circle:");
        double radius = sc.nextDouble();

        double area = PI * radius * radius;
        System.out.println(area);
        sc.close();
    }

}
