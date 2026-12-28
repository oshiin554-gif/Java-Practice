public class SecondMin{
public static void main(String  args[]) {
    int arr[] = { 10, 90, 55, 4, 70, 1};
        int min = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        //traverse through the array for finding second min 
        for(int i = 0; i < arr.length; i++){
            if (arr[i] < min){
                min2 = min;
                min = arr[i];
            }
        }
       
        System.out.println("The 2nd minimum arr is = " + min2);
}
}