public class Minimum {
    public static void main(String args[]){
        int [] n = { 5, 55, 78, 90, 2, 18};
        int min = Integer.MAX_VALUE;
        for(int i = 1; i < n.length; i++){

            //finding the minimun from the array 
            if ( n[i] < min){
                min = n[i];
            }
        }
        System.out.println(min);
    }
    
}
