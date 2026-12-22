public class  AvgEven{
    public static void main(String[] args) {
        int arr[] = {6, 4, 9, 12, 3, 8, 15};
           int count = 0; 
        int sum = 0;
        int avg;
        for(int i = 0; i < arr.length; i++){
            if( arr[i] % 2 == 0){
                sum = sum + arr[i];
                count++;
            }
        }
        avg = sum / count;
        System.out.println(avg);
    }
}