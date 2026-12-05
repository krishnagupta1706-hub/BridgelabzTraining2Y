import java.util.Scanner;
import java.util.Stack;

public class QueueUsingTwoStacks {
    static Stack<Integer> stack1 = new Stack<>();
    static Stack<Integer> stack2 = new Stack<>();

    static void enqueue(int value) {
        stack1.push(value);
    }

    static int dequeue() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            return -1;
        }

        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        return stack2.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter queue elements:");
        for (int i = 0; i < n; i++) {
            enqueue(sc.nextInt());
        }

        System.out.println("Queue elements (front to rear):");
        while (!stack1.isEmpty() || !stack2.isEmpty()) {
            System.out.print(dequeue() + " ");
        }
        System.out.println();
        sc.close();
    }
}
