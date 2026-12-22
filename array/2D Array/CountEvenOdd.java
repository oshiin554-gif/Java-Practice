public class CountEvenOdd {
    public static void CountAndPrint(int arr[][]) {

        // creating variable for counting even and odd num
        int countEven = 0;
        int countOdd = 0;

        // treverse 2D array for count even and odd elements
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                // checking even num and counting them
                if (arr[i][j] % 2 == 0) {
                    countEven++;

                    // counting odd num
                } else {
                    countOdd++;
                }
            }
        }

        // printing count of even and odd
        System.out.println(countEven);
        System.out.println(countOdd);
    }

    public static void main(String[] args) {
        int arr[][] = {
                { 10, 5, 2, 80, 45 },
                { 33, 55, 66, 79, 20 },
                { 12, 25, 59, 60, 90 }
        };

        CountAndPrint(arr);
    }
}