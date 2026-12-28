public class PrintlastRow{
    public static void main(String[] args) {

        //declaring the 2D array
        int arr[][] = {
         {10, 20, 30},
         {40, 50, 60},
         {70, 80, 90}
        };

        //craeting and  lastrow variable  
        int  lastrow = arr.length-1;

        //traversing through rows  
        for(int j= 0; j<arr[lastrow].length; j++){

            //printing the last row only
                System.out.print(arr[lastrow][j] + " ");   
            }
             System.out.println();
     }
}
