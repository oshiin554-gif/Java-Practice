public class PrintFirstRow{
    public static void main(String[] args) {
        int arr[][] = {
         {10, 20, 30},
         {40, 50, 60},
         {70, 80, 90}
        };

        int  lastrow = arr.length-1;
        for(int j= 0; j<arr[lastrow].length; j++){
                System.out.print(arr[lastrow][j] + " ");   
            }
             System.out.println();
     }
}
