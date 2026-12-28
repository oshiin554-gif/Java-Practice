public class FindSum {
    public static int Sum(int[] num) {
        int sum = 0;

        // Calculate the sum of array elements
        for (int i = 0; i < num.length; i++) {
            sum = sum + num[i];
        }
        return sum;
    }

    public static void main(String args[]) {
        int[] num = {2, 8, 15, 5};

        // Call method and store the result
        int result = Sum(num);

        // Print the sum
        System.out.println(result);
    }
}