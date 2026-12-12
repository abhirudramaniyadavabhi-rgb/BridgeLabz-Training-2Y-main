import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int value : nums) values.add(value);

        int longest = 0;
        for (int value : values) {
            // Begin counting only at the first value of a sequence.
            if (value == Integer.MIN_VALUE || !values.contains(value - 1)) {
                int current = value;
                int length = 1;

                while (current != Integer.MAX_VALUE && values.contains(current + 1)) {
                    current++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextInt();

        System.out.println("Longest consecutive sequence length: " + longestConsecutive(nums));
        sc.close();
    }
}
