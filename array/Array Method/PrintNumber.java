public class PrintNumber{
    public static void Print(int[] num){
        for(int i = 0 ; i < num.length; i++){
            System.out.println(num[i]);
        }
    }
    public static void main (String args []){
        int num [] = { 10, 20, 30, 40, 50};
         Print(num);
        
    }
}