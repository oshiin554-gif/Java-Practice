public class SearchingElement{
    public static void FindandPrint(int arr[][]){
        int target = 35;
        boolean found = false;
        for(int i = 0; i<arr.length; i++){
            for(int j =0; j<arr[0].length; j++){
                if(arr[i][j] == target){
                    found = true;
                    System.out.println("Target found at row and column  " + "(" + i + "," + j + ")");
                } 
            }if(found){
                    break;
                }
        }
        if(!found){
            System.out.println("The target was not found.");
        }
    }
    public static void main(String[] args) {
        int arr[][]= { 
            {5, 10, 15},
            {20, 25, 30},
            {35, 40, 45}
        };
        FindandPrint(arr);
    }
}