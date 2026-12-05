import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSumProblem {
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

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int required = target - arr[i];

            if (map.containsKey(required)) {
                System.out.println("Indices: " + map.get(required) + " and " + i);
                sc.close();
                return;
            }

            map.put(arr[i], i);
        }

        System.out.println("No solution found.");
        sc.close();
    }
}
