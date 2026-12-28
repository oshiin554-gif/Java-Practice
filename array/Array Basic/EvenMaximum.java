public class EvenMaximum {
    public static void main(String args[]) {

        // declarig array
        int[] even = { 2, 5, 55, 78, 90, 95, 75 };

        int max = Integer.MIN_VALUE;

        // traversing for finding even maximum from array
        for (int i = 0; i < even.length; i++) {
            if (even[i] % 2 == 0) {
                if (even[i] > max) {
                    max = even[i];
                }
            }
        }

        // rpinting max even array
        System.out.println("Largest even num is = " + max);
    }

}
