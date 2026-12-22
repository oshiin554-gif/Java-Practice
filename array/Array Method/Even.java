public class Even{
    public static void EvenNum( int[] num){
           
        for (int i = 0; i < num.length; i++){
            if(i % 2 == 0){
                System.out.println(num[i]);
            }
         }
    }
    public static void main(String args[]){
        int num [] = { 2, 5, 26, 77, 80, 42};
            EvenNum(num);
        
    }
}