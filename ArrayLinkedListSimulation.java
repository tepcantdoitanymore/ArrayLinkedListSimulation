import java.util.Scanner;

public class ArrayLinkedListSimulation {
    private int[] elements; 
    private int size;      

    public ArrayLinkedListSimulation() {
        elements = new int[5]; // capacity
        size = 0;
    }

   //add
    public void add(int value) {
        if (size == elements.length) {
            int[] newArray = new int[elements.length + 1];
            for (int i = 0; i < elements.length; i++) {
                newArray[i] = elements[i];
            }
            elements = newArray;
        }
        elements[size] = value;
        size++;
    }

    //Removes and returns the first element (head)
    public int poll() {
        if (size == 0) return -1;
        int head = elements[0];
        for (int i = 1; i < size; i++) {
            elements[i - 1] = elements[i];
        }
        size--;
        return head;
    }

    //Returns the first element without removing it.
    public int peek() {
        if (size == 0) return -1;
        return elements[0];
    }

    //Removes and returns the last element (tail).
    public int pop() {
        if (size == 0) return -1;
        int tail = elements[size - 1];
        size--;
        return tail;
    }

    //display
    public void display() {
        if (size == 0) {
            System.out.println("[]");
            return;
        }
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(elements[i]);
            if (i < size - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    //main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayLinkedListSimulation list = new ArrayLinkedListSimulation();
        boolean running = true;

        System.out.println("=== Array Linked List Simulation ===");

        while (running) {
            System.out.println("\nChoose operation:");
            System.out.println("1. Add");
            System.out.println("2. Poll");
            System.out.println("3. Peek");
            System.out.println("4. Pop");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter number to add: ");
                    try {
                        int value = Integer.parseInt(sc.nextLine());
                        list.add(value);
                        System.out.println("Added: " + value);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter an integer.");
                    }
                    break;

                case "2":
                    int polled = list.poll();
                    if (polled == -1) System.out.println("List is empty.");
                    else System.out.println("Polled: " + polled);
                    break;

                case "3":
                    int peeked = list.peek();
                    if (peeked == -1) System.out.println("List is empty.");
                    else System.out.println("Peek: " + peeked);
                    break;

                case "4":
                    int popped = list.pop();
                    if (popped == -1) System.out.println("List is empty.");
                    else System.out.println("Popped: " + popped);
                    break;

                case "5":
                    list.display();
                    break;

                case "6":
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
