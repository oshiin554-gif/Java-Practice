import java.util.*;

public class EvenSum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int[] even = new int[6];
        int sum = 0;

        // Take array elements as input
        for (int i = 0; i < even.length; i++) {
            even[i] = sc.nextInt();
        }

        // Calculate the sum of even numbers
        for (int i = 0; i < even.length; i++) {
            if (even[i] % 2 == 0) {
                sum = sum + even[i];
            }
        }

        System.out.println(sum);
        sc.close();
    }
}