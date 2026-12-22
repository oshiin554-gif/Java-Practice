public class ContainDuplicate{
  public static void main(String[] args) {
    int num [] = { 1, 2, 3, 1};
    boolean duplicate = false;
     for (int i = 0; i<num.length; i++){
        for(int j = 1; j<num.length; j++){
           if(num[i] == num[j]){
            duplicate = true;
            break;
           }
        }
    }
    //Time complexity = O(n2)
    if(duplicate = true){
        System.out.println("True");
    } else{
        System.out.println("False");
    }
  }  
}