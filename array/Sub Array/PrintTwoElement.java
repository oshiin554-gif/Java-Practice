public class PrintTwoElement{
public static void main(String args[]){
    int arr [] = {5, 10, 15, 20};
 for(int i = 0; i < arr.length; i++){
    for(int j = i + 1; j < i + 2; j++){
        for (int k = i; k <= j; k++){
            System.out.print( arr[k] + " ");
        } 
        System.out.println();
    }
 }
 }
}