public class PrintIndex{
    public static void main(String args[]){
        int arr [] = { 20, 50, 60, 22, 10, 90};
        int target = 90;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                System.out.println(" The index num of the target " + target + " is = " + i);
                break;
            }
        }
    }
}