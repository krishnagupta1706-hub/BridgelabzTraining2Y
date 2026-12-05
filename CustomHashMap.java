import java.util.Scanner;

public class CustomHashMap {
    static class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    static class MyHashMap {
        Node[] buckets = new Node[10];

        int hash(int key) {
            return Math.floorMod(key, buckets.length);
        }

        void put(int key, int value) {
            int index = hash(key);
            Node current = buckets[index];

            while (current != null) {
                if (current.key == key) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }

            Node newNode = new Node(key, value);
            newNode.next = buckets[index];
            buckets[index] = newNode;
        }

        int get(int key) {
            int index = hash(key);
            Node current = buckets[index];

            while (current != null) {
                if (current.key == key) {
                    return current.value;
                }
                current = current.next;
            }

            return -1;
        }

        void remove(int key) {
            int index = hash(key);
            Node current = buckets[index];
            Node previous = null;

            while (current != null) {
                if (current.key == key) {
                    if (previous == null) {
                        buckets[index] = current.next;
                    } else {
                        previous.next = current.next;
                    }
                    System.out.println("Key deleted.");
                    return;
                }

                previous = current;
                current = current.next;
            }

            System.out.println("Key not found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyHashMap map = new MyHashMap();

        while (true) {
            System.out.println("\n1. Insert  2. Get  3. Delete  0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 0) {
                break;
            } else if (choice == 1) {
                System.out.print("Enter key and value: ");
                int key = sc.nextInt();
                int value = sc.nextInt();
                map.put(key, value);
                System.out.println("Value inserted.");
            } else if (choice == 2) {
                System.out.print("Enter key: ");
                int key = sc.nextInt();
                int value = map.get(key);

                if (value == -1) {
                    System.out.println("Key not found.");
                } else {
                    System.out.println("Value: " + value);
                }
            } else if (choice == 3) {
                System.out.print("Enter key: ");
                map.remove(sc.nextInt());
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
