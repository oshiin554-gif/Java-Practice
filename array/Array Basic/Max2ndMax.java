public class Max2ndMax {
    public static void main(String[] args) {
        int arr[] = { 10, 25, 7, 40, 18 };

        int max = Integer.MIN_VALUE;
        int Smax = Integer.MIN_VALUE;
        
        for (int i = 1; i < arr.length; i++) {
            // Check if the current element is greater than max
            if (arr[i] > max) {
                Smax = max;
                max = arr[i];

            }
        }
        System.out.println(max);
        System.out.println(Smax);
    }
}