public class PrintPassAndMinIndex {
    public static void Printing(int[] num) {
        
        // creating variable for num.length
        int n = num.length;

        // starting outer loop for comparison and sorting
        for (int i = 0; i < n - 1; i++) {

            // minimum Index for sorting
            int minIndex = i;

            // starting outer loop for comparison of every element
            for (int j = i + 1; j < n; j++) {
                if (num[j] < num[minIndex]) {
                    minIndex = j;
                }
            }
            // printing minIndex that is going to change after every comparison
            System.out.println(" The minindex that change after every pass is =  " + minIndex);

            // swap elements
            int temp = num[i];
            num[i] = num[minIndex];
            num[minIndex] = temp;

            // loop for printing every pass
            for (int a = 0; a < n; a++) {
                System.out.print(num[a] + " ");
            }

            System.out.println();
        }

    }

    public static void main(String[] args) {
        int[] num = { 12, 7, 15, 3, 10, 1 };
        Printing(num);
    }
}