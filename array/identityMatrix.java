public class identityMatrix {

    public static boolean CheckIdentityDiagonal(int arr[][]) {

        // Traverse every element of the matrix
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                // Diagonal elements must be 1
                if (i == j && arr[i][j] != 1) {
                    return false;
                }

                // Non-diagonal elements must be 0
                if (i != j && arr[i][j] != 0) {
                    return false;
                }
            }
        }
        // All elements satisfy identity matrix conditions
        return true;
    }

    public static void main(String[] args) {

        int[][] arr = {
                { 1, 0, 0 },
                { 0, 1, 0 },
                { 0, 0, 1 }
        };
        if (CheckIdentityDiagonal(arr)) {
            System.out.println("The given array is Identity Diagonal");
        } else {
            System.out.println("The array is not Identity Diagonal");
        }
    }
}