import java.util.Scanner;

public class CircularTourProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of petrol pumps: ");
        int n = sc.nextInt();

        int[] petrol = new int[n];
        int[] distance = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter petrol and distance for pump " + (i + 1) + ": ");
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();
        }

        int start = 0;
        int balance = 0;
        int total = 0;

        for (int i = 0; i < n; i++) {
            int difference = petrol[i] - distance[i];
            balance += difference;
            total += difference;

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }

        if (total < 0 || start == n) {
            System.out.println("No possible circular tour.");
        } else {
            System.out.println("Starting pump: " + (start + 1));
        }

        sc.close();
    }
}
