
public class Target {
    public static void main(String[] args) {
        int num[] = { 10, 20, 25, 40, 50 };
        array(num);
    }

    public static int array(int num[]) {
        int target = 40;
        boolean found = false;

        // Search for the target in the array
        for (int i = 0; i < num.length; i++) {
            if (num[i] == target) {
                System.out.println("The target is found at index = " + i);
                found = true;
                break;
            }
        }

        // Check whether the target was found
        if (found) {
            System.out.println("Array found");
        } else {
            System.out.println("Target not found");
        }

        return target;
    }
}
