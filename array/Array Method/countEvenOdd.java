public class countEvenOdd {
    public static int Print(int arr[]) {
        int Counteven = 0;
        int Countodd = 0;

        for (int i = 0; i < arr.length; i++) {

            // Check whether the element is even or odd
            if (arr[i] % 2 == 0) {
                Counteven++;
            } else {
                Countodd++;
            }
        }

        // Print total even and odd numbers
        System.out.println(Counteven);
        System.out.println(Countodd);

        return Counteven;
    }

    public static void main(String[] args) {
        int arr[] = { 10, 15, 20, 25, 30, 35, 40 };

        Print(arr);
    }
}