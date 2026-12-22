public class FindSum{
    public static int Sum(int[] num){
        int sum = 0;
        for(int i = 0; i< num.length; i++){
            sum = sum + num[i];
        }
        return sum;
    }
    public static void main(String args[]){
        int[] num = { 2, 8, 15, 5};
          int result = Sum(num);
          System.out.println(result);
  }
}