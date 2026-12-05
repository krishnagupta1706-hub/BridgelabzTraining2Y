import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        Set<Integer> set = new HashSet<>();
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        int longest = 0;

        for (int value : set) {
            if (!set.contains(value - 1)) {
                int current = value;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        System.out.println("Length of longest consecutive sequence: " + longest);
        sc.close();
    }
}
