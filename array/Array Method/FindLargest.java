public class FindLargest{
    public static int Max( int[] num){
        int max = 0;
        for(int i = 0; i < num.length; i++){
           if( num[i] > max){
            max = num[i];
           }
        }
        return max;
    }
    public static void main(String args[]){
        int num [] = { 90, 55, 95, 30, 100, 25, 69};
       int n =  Max(num);
       System.out.println(n);
    }
}