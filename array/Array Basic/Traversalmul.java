public class Traversalmul {
    public static void main(String args[]){

        int [] mul = { 4, 5, 6, 10 };

        //traversing and multiplying the array elements 
        for(int i = 0; i < mul.length; i++){
            mul[i] = mul[i] * 2;
            System.out.println(mul[i]);
        }
    }
    
}
