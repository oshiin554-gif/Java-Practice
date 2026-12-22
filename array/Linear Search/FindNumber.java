public class FindNumber{
    public static void main(String args[]){
        int num[] = { 10, 30, 55, 70, 80};
        int target = 100;
        boolean  found = false;
        for( int i = 0; i < num.length; i++){
           if( num[i] == target){
            found = true;
            break;
           }
        }
        if(found){
            System.out.println("The target is found" + target);
        }
        else{
           System.out.println("The target is not in the list.");
        }
    }
}