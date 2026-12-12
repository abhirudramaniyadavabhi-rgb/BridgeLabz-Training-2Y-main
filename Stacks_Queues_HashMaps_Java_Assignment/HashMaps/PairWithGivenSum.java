import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class PairWithGivenSum {
    public static boolean hasPair(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();

        for (int value : arr) {
            int needed = target - value;
            if (seen.contains(needed)) {
                System.out.println("Pair found: " + needed + " and " + value);
                return true;
            }
            seen.add(value);
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();

        if (!hasPair(arr, target)) System.out.println("No pair found");
        sc.close();
    }
}
