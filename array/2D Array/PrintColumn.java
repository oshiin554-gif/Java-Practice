public class PrintColumn{
    public static void PrintParticularcolumn(int arr[][]){

    //creating variable coulumn 
       int  column = 0;

    //travering the column 
        for(int i = 0; i<arr.length; i++){
           if (column < arr[i].length){

            // printing the first column 
            System.out.print(arr[i][column]+ " ");
           }    
        }
    }
    public static void main(String[] args) {
        int arr[][]={
            {10, 20,},
            {50, 100, 30},
            {5, 10, }
        };
        PrintParticularcolumn(arr);
    }
}