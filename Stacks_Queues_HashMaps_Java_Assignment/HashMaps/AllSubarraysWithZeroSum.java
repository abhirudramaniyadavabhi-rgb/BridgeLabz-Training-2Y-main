import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AllSubarraysWithZeroSum {
    // Prints every zero-sum subarray using 0-based start and end indices.
    public static void printZeroSumSubarrays(int[] arr) {
        Map<Long, List<Integer>> prefixIndices = new HashMap<>();
        prefixIndices.put(0L, new ArrayList<>());

        long prefixSum = 0;
        boolean found = false;

        for (int end = 0; end < arr.length; end++) {
            prefixSum += arr[end];

            if (prefixIndices.containsKey(prefixSum)) {
                for (int previousIndex : prefixIndices.get(prefixSum)) {
                    int start = previousIndex + 1;
                    System.out.println("Start: " + start + ", End: " + end);
                    found = true;
                }
            }

            prefixIndices.computeIfAbsent(prefixSum, key -> new ArrayList<>()).add(end);
        }

        if (!found) System.out.println("No zero-sum subarray found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        printZeroSumSubarrays(arr);
        sc.close();
    }
}
