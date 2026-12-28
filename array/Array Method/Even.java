public class Even {
    public static void EvenNum(int[] num) {

        // Loop through the array
        for (int i = 0; i < num.length; i++) {

            // Check if the index is even
            if (i % 2 == 0) {
                System.out.println(num[i]);
            }
        }
    }

    public static void main(String args[]) {
        int num[] = { 2, 5, 26, 77, 80, 42 };

        // Call the method to print elements at even indexes
        EvenNum(num);
    }
}