import java.util.*;

public class TraversalUserInput {
  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);
    int[] id = new int[5];

    //traversing and taking user input 
    for (int i = 0; i < id.length; i++) {
      id[i] = sc.nextInt();
    }
    for (int i = 0; i < id.length; i++) {
      System.out.println("User Id's are :  " + id[i]);
    }
    sc.close();
  }

}
