public class FormulaSubArray{
    public static void main(String args[]){
        int arr [] = { 5, 10, 15, 20 };
         int n = arr.length;
         int countSubArray =(int) n *( n + 1) /2;
         System.out.println("The total possible  element of subarray is = " + countSubArray);
    }
}
