public class ParamtrReturnty {
    public static int cube(int num){
          return num*num*num;
    }
    public static void main(String args[]){
        int n = 2;
        cube(n);
        System.out.println(n);
        System.out.println(cube(n));
    }
}
