import java.util.Scanner;

public class CircularTourProblem {
    // Returns the zero-based starting pump, or -1 if completing the tour is impossible.
    public static int findStartingPump(int[] petrol, int[] distance) {
        if (petrol.length != distance.length || petrol.length == 0) return -1;

        int totalSurplus = 0;
        int currentSurplus = 0;
        int start = 0;

        for (int i = 0; i < petrol.length; i++) {
            int difference = petrol[i] - distance[i];
            totalSurplus += difference;
            currentSurplus += difference;

            if (currentSurplus < 0) {
                start = i + 1;
                currentSurplus = 0;
            }
        }

        return totalSurplus >= 0 && start < petrol.length ? start : -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] petrol = new int[n];
        int[] distance = new int[n];

        for (int i = 0; i < n; i++) {
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();
        }

        int answer = findStartingPump(petrol, distance);
        System.out.println(answer == -1 ? "Not possible" : "Starting pump index: " + answer);
        sc.close();
    }
}
