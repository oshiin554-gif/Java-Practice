public class AvgEven {
    public static void main(String[] args) {

        // declaring array
        int arr[] = { 6, 4, 9, 12, 3, 8, 15 };
        int count = 0;
        int sum = 0;
        int avg;

        // traving and checking the even from the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {

                // add the even and count
                sum = sum + arr[i];
                count++;
            }
        }

        // finding the average and print
        avg = sum / count;
        System.out.println(avg);
    }
}