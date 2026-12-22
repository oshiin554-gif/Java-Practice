 public class ThreeSum{
  public static void main(String[] args) {
    int num [] = {-1, 0, 1, 2, -1, -4};
    int sum = 0 ;
    for(int i = 0; i<num.length; i++){
        for(int j = i + 1; j<num.length; j++){
            for(int k =j+1; k<num.length; k++){
                    sum = num[i] + num[j]+ num[k];
                    if(sum==0){
                   System.out.println(num[i] + " " + num[j] + " " + num[k]);}      
            }
        }
    }
  }
 }