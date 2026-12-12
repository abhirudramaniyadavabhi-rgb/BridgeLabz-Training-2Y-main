import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {
    // Returns the indices of two different elements whose sum equals target.
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];
            if (indexByValue.containsKey(needed)) {
                return new int[]{indexByValue.get(needed), i};
            }
            indexByValue.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) nums[i] = sc.nextInt();
        int target = sc.nextInt();

        int[] answer = twoSum(nums, target);
        if (answer[0] == -1) System.out.println("No solution");
        else System.out.println("Indices: " + Arrays.toString(answer));
        sc.close();
    }
}
