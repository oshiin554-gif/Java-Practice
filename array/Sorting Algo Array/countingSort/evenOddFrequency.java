import java.util.Arrays;

public class evenOddFrequency {

  public static void PrintEvenOdd(int[] arr) {

    int max = 0;

    // Find the maximum element to create the count array
    for (int i = 0; i < arr.length; i++) {
      max = Math.max(max, arr[i]);
    }

    int countEven = 0;
    int countOdd = 0;

    // Create a frequency array to store the count of each element
    int count[] = new int[max + 1];

    for (int i = 0; i < arr.length; i++) {

      // Store the frequency of each element
      count[arr[i]]++;

      // Count total even and odd numbers, including duplicates
      if (arr[i] % 2 == 0) {
        countEven++;
      } else {
        countOdd++;
      }
    }

    int index = 0;

    // Rebuild the original array in sorted order using frequencies
    for (int i = 0; i < count.length; i++) {

      while (count[i] > 0) {
        arr[index] = i;
        index++;

        // Decrease frequency after placing the element
        count[i]--;
      }
    }

    System.out.println("Counts Of Total Even num including duplicates = " + countEven);
    System.out.println("Counts Of Total Odd num including duplicates = " + countOdd);
  }

  public static void main(String[] args) {

    int arr[] = { 2, 4, 3, 2, 5, 4, 6, 3, 2 };

    PrintEvenOdd(arr);

    System.out.println(Arrays.toString(arr));
  }
}