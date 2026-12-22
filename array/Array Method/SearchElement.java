   public class SearchElement{
   public static void main(String[] args) {
        int num[] = { 10, 20, 25, 40, 50};
         array(num);
        
    }
        public static int array(int num []){
            int target = 40;
            for(int i = 0; i < num.length; i++){
                if(num[i] == target){
                    System.out.println("The target is found  at index = " + i);
                }
            }
            boolean found = false;
        if(found){
            found = true;
            System.out.println("Array found");
        }
        return  target;
    }
}