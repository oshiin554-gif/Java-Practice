public class Print2ndRow {
    public static void Printing2Row(int arr[][]) {

        //initializing loop for printing 2nd row
        for (int i = 1; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                System.out.println(arr[i][j]);

            }
            // break because we need to print only 2nd row
            break;
        }
    }

    public static void main(String[] args) {
        int arr[][] = {
                { 10, 20, 5, 4 },
                { 15, 20, 25 },
                { 2, 4, 8, 10 }
        };
        Printing2Row(arr);
    }
}