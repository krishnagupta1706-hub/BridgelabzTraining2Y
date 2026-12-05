import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class PairWithGivenSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        Set<Integer> seen = new HashSet<>();
        boolean found = false;

        for (int value : arr) {
            int required = target - value;

            if (seen.contains(required)) {
                System.out.println("Pair found: " + required + " and " + value);
                found = true;
                break;
            }

            seen.add(value);
        }

        if (!found) {
            System.out.println("No pair found.");
        }

        sc.close();
    }
}
