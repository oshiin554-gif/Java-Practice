import java.util.Arrays;

public class CreateCopy{
    public static void main(String[] args) {
         int arr[] =  {10, 20, 30, 40, 50};
         int copy[] = arr.clone();
         System.out.println(Arrays.toString(arr));
         System.out.println(Arrays.toString(copy));
         copy[4] = 100;
         System.out.println(Arrays.toString(arr));
         System.out.println(Arrays.toString(copy));
    }

 }