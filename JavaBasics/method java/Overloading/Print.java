public class Print {
    public static void print(int a , int b){
         System.out.println(a+b);
    }
    public static void print(int a, int b, int c){
     System.out.println(a + b + c);
    }
    public static void main(String args[]){
        int a = 5;
        int b = 10;
        int c = 20;
        print( a, b);
        print( a , b, c);
    }
    
}
