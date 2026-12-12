import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

// Queue implemented using two stacks. Enqueue and dequeue are amortized O(1).
public class QueueUsingStacks {
    private final Deque<Integer> input = new ArrayDeque<>();
    private final Deque<Integer> output = new ArrayDeque<>();

    public void enqueue(int value) {
        input.push(value);
    }

    public int dequeue() {
        moveIfNeeded();
        if (output.isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return output.pop();
    }

    public int peek() {
        moveIfNeeded();
        if (output.isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return output.peek();
    }

    public boolean isEmpty() {
        return input.isEmpty() && output.isEmpty();
    }

    private void moveIfNeeded() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueUsingStacks queue = new QueueUsingStacks();

        // Input: number of operations, followed by operations such as:
        // enqueue 10 | enqueue 20 | dequeue | peek
        int q = sc.nextInt();
        while (q-- > 0) {
            String operation = sc.next();
            if (operation.equalsIgnoreCase("enqueue")) {
                queue.enqueue(sc.nextInt());
            } else if (operation.equalsIgnoreCase("dequeue")) {
                if (queue.isEmpty()) System.out.println("Queue is empty");
                else System.out.println(queue.dequeue());
            } else if (operation.equalsIgnoreCase("peek")) {
                if (queue.isEmpty()) System.out.println("Queue is empty");
                else System.out.println(queue.peek());
            }
        }
        sc.close();
    }
}
