public class NoSearch2{
    public static void main(String args[]){
        int num [] = {5, 10, 15, 20, 25};
        int target = 15;
        int left = 0;
        int right = num.length + 1;
        while (left <= right){
            int mid = (left + right) / 2;
            if(num[mid] == target){
                System.out.println("Found the mid at index num = " + mid);
                break;
            }
            else if (num[mid] < target){
            left = mid +1;
            }
            else{
                right =  mid -1;
            }
        }
    }
}