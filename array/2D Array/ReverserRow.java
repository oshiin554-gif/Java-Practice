public class ReverserRow{
    public static void main(String[] args) {

        //declaring the 2D array 
        int arr[][] = {
            {10, 20, 30},
            {40, 50, 60}
        };

        //traversing from the last row to first and columns through nested loop 
        for(int i = arr.length-1; i>=0; i--){
            for(int j = 0; j<arr[i].length; j++){

                //printing them in reverse order 
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}