import java.util.Scanner;
import java.util.Stack;

public class SortStackUsingRecursion {
    static void sortStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int value = stack.pop();
        sortStack(stack);
        insertInSortedStack(stack, value);
    }

    static void insertInSortedStack(Stack<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() >= value) {
            stack.push(value);
            return;
        }

        int top = stack.pop();
        insertInSortedStack(stack, value);
        stack.push(top);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter stack elements:");
        for (int i = 0; i < n; i++) {
            stack.push(sc.nextInt());
        }

        sortStack(stack);

        System.out.println("Elements in ascending order:");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
        sc.close();
    }
}
