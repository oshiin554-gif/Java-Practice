import java.util.Arrays;
public class CreateCopy{
    public static void main(String[] args) {

         // Original array
         int arr[] = {10, 20, 30, 40, 50};

         // Create a separate copy of the original array using clone()
         int copy[] = arr.clone();

         // Print original and copied arrays
         System.out.println(Arrays.toString(arr));
         System.out.println(Arrays.toString(copy));

         // Change the last element of the copied array
         copy[4] = 100;

         // Print both arrays after modification
         System.out.println(Arrays.toString(arr));
         System.out.println(Arrays.toString(copy));
    }
}