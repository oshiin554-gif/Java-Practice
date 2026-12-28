public class ContainDuplicate {
  public static void main(String[] args) {

    int num[] = { 1, 2, 3, 1 };

    boolean duplicate = false;

    // Check each element with the remaining elements
    for (int i = 0; i < num.length; i++) {

      for (int j = i + 1; j < num.length; j++) {

        // Check if two elements are equal
        if (num[i] == num[j]) {
          duplicate = true;
          break;
        }
      }

      // Stop if duplicate is found
      if (duplicate) {
        break;
      }
    }

    // Print the result
    if (duplicate) {
      System.out.println("True");
    } else {
      System.out.println("False");
    }
  }
}

// Time Complexity: O(n²)
// Space Complexity: O(1)