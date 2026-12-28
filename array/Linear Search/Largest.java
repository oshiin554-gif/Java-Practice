public class Largest {

    public static int getlargest(int num[]) {

        // Assume the smallest possible integer as the initial largest value
        int largest = Integer.MIN_VALUE;

        // Traverse the array to find the largest element
        for (int i = 0; i < num.length; i++) {

            // Update largest if the current element is greater
            if (largest < num[i]) {
                largest = num[i];
            }
        }

        return largest;
    }

    public static void main(String args[]) {

        int num[] = {10, 50, 30, 79, 99, 55, 40};

        // Print the largest element of the array
        System.out.println("The largest num is = " + getlargest(num));
    }
}