public class FirstLastOccur {
    public static void main(String[] args) {
        int arr[] = {7, 12, 5, 12, 18, 9, 12, 20, 12, 4};
        int target = 12;

        int first_Occur = Integer.MIN_VALUE;
        int last_Occur = Integer.MIN_VALUE;

        // Find the first occurrence of the target
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                first_Occur = i;
                break;
            }
        }

        // Find the last occurrence of the target
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                last_Occur = i;
            }
        }

        System.out.println("The first index of the target value is = " + first_Occur);
        System.out.println("Last index of the target value is = " + last_Occur);
    }
}