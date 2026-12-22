  public class targetReturn{
  public static int Search(int [] arr){
       int target = 45;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = { 10, 25, 30, 45, 50};
        System.out.println(Search(arr));
    }
}
 