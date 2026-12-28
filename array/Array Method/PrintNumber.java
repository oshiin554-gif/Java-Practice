public class PrintNumber {
    public static void Print(int[] num) {
        // Print each array element
        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);
        }
    }

    public static void main(String args[]) {
        int num[] = {10, 20, 30, 40, 50};

        // Pass array to the method
        Print(num);
    }
}