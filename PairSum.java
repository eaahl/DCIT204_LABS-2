import java.util.Scanner;

public class PairSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Prompt for array size
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Create and fill the array
        int[] arr = new int[n];

        // Accept elements
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        //Prompt for target sum
        System.out.print("Enter the Target Sum: ");
        int target = scanner.nextInt();

        //Brute Force (Nested Loop) search
        boolean found = false;

        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n && !found; j++) {
                if (arr[i] + arr[j] == target) {
                    // Step 5: Display the found pair
                    System.out.println("\n----- PAIR FOUND -----");
                    System.out.println("Index 1        : " + i + "  (Value: " + arr[i] + ")");
                    System.out.println("Index 2        : " + j + "  (Value: " + arr[j] + ")");
                    System.out.println("Equation       : " + arr[i] + " + " + arr[j] + " = " + target);
                    System.out.println("-----------------------");
                    found = true;
                }
            }
        }

        //No pair found
        if (!found) {
            System.out.println("\nNo pair of numbers in the array sums to " + target + ".");
        }

        scanner.close();
    }
}