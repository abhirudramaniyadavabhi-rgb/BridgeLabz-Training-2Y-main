import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class SortStackUsingRecursion {
    // Inserts value at its correct position in an already sorted stack.
    private static void insertSorted(Deque<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }

        int top = stack.pop();
        insertSorted(stack, value);
        stack.push(top);
    }

    // After sorting, the smallest element is at the bottom and largest at the top.
    public static void sort(Deque<Integer> stack) {
        if (stack.isEmpty()) return;

        int top = stack.pop();
        sort(stack);
        insertSorted(stack, top);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) stack.push(sc.nextInt());

        sort(stack);
        System.out.println("Stack from top to bottom (largest to smallest):");
        while (!stack.isEmpty()) System.out.print(stack.pop() + " ");
        System.out.println();
        sc.close();
    }
}
