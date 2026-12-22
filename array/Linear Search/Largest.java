public class Largest{
    public static int getlargest(int num[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i <num.length; i++){
            if(largest < num[i]){
                largest = num[i];
            }
        }
        return largest;
    }
    public static void main(String args[]){
        int num [] = { 10, 50, 30, 79, 99, 55, 40};
        System.out.println("the largest num is = " + getlargest(num));
    }
}