import java.util.*;

public class SumInput {
  public static void main(String args[]) {

    // import input method
    Scanner sc = new Scanner(System.in);
    int[] num = new int[2];
    int sum = 0;

    // taking array input
    for (int i = 0; i < num.length; i++) {
      num[i] = sc.nextInt();
    }

    // adding the array elements
    for (int i = 0; i < num.length; i++) {
      sum = sum + num[i];
    }

    System.out.println(" Sum of array num is = " + sum);
    sc.close();
  }
}