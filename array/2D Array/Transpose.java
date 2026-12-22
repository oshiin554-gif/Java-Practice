public class Transpose {
    public static void transposeArray(int arr[][]) {

        // creating new arr for transpose
        int transpose[][] = new int[arr[0].length][arr.length];

        // transpose logic
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                transpose[j][i] = arr[i][j];
            }
        }

        // printing transpose
        for (int i = 0; i < transpose.length; i++) {
            for (int j = 0; j < transpose[0].length; j++) {

                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int arr[][] = {
                { 10, 20, 30 },
                { 40, 50, 60 }
        };

        // calling method
        transposeArray(arr);
    }
}