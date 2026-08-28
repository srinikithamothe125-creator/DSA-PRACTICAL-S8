
import java.util.*;

public class Experiment6 {

    // =========================================================
    // PART 1: SEQUENCE ALIGNMENT
    // =========================================================

    public static void sequenceAlignment(
            String s1,
            String s2,
            int match,
            int mismatch,
            int gap) {

        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];

        // Initialize first row
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j * gap;
        }

        // Initialize first column
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i * gap;
        }

        // Fill DP table
        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                int diagonal;

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    diagonal = dp[i - 1][j - 1] + match;
                } else {
                    diagonal = dp[i - 1][j - 1] + mismatch;
                }

                int delete = dp[i - 1][j] + gap;
                int insert = dp[i][j - 1] + gap;

                dp[i][j] = Math.max(
                        diagonal,
                        Math.max(delete, insert)
                );
            }
        }

        // Traceback to find alignment
        StringBuilder aligned1 = new StringBuilder();
        StringBuilder aligned2 = new StringBuilder();

        int i = m;
        int j = n;

        while (i > 0 || j > 0) {

            if (i > 0 && j > 0) {

                int score;

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    score = dp[i - 1][j - 1] + match;
                } else {
                    score = dp[i - 1][j - 1] + mismatch;
                }

                if (dp[i][j] == score) {

                    aligned1.append(s1.charAt(i - 1));
                    aligned2.append(s2.charAt(j - 1));

                    i--;
                    j--;
                    continue;
                }
            }

            if (i > 0 &&
                    dp[i][j] == dp[i - 1][j] + gap) {

                aligned1.append(s1.charAt(i - 1));
                aligned2.append('-');

                i--;

            } else {

                aligned1.append('-');
                aligned2.append(s2.charAt(j - 1));

                j--;
            }
        }

        aligned1.reverse();
        aligned2.reverse();

        System.out.println("\nSequence Alignment Result");
        System.out.println("--------------------------");

        System.out.println("Sequence 1 : " + s1);
        System.out.println("Sequence 2 : " + s2);

        System.out.println("\nOptimal Alignment:");

        System.out.println("Aligned 1  : " + aligned1);
        System.out.println("Aligned 2  : " + aligned2);

        System.out.println("\nAlignment Score = " + dp[m][n]);

        // Display DP table
        System.out.println("\nSequence Alignment DP Table:");

        for (i = 0; i <= m; i++) {

            for (j = 0; j <= n; j++) {

                System.out.printf("%4d", dp[i][j]);
            }

            System.out.println();
        }
    }


    // =========================================================
    // PART 2: BITMASK DYNAMIC PROGRAMMING
    // Traveling Salesman Problem
    // =========================================================

    static int[][] distance;
    static int[][] dp;
    static int[][] parent;

    static int n;

    static final int INF = 1000000000;

    public static int tsp(int mask, int current) {

        // All cities visited
        if (mask == (1 << n) - 1) {

            return distance[current][0];
        }

        if (dp[mask][current] != -1) {

            return dp[mask][current];
        }

        int best = INF;
        int bestCity = -1;

        for (int city = 0; city < n; city++) {

            // Check whether city has not been visited
            if ((mask & (1 << city)) == 0) {

                int newMask = mask | (1 << city);

                int cost =
                        distance[current][city]
                        + tsp(newMask, city);

                if (cost < best) {

                    best = cost;
                    bestCity = city;
                }
            }
        }

        parent[mask][current] = bestCity;

        return dp[mask][current] = best;
    }


    public static void printTSPPath() {

        int mask = 1;
        int current = 0;

        System.out.print("Optimal TSP Path: ");

        System.out.print("City " + (current + 1));

        while (mask != (1 << n) - 1) {

            int next = parent[mask][current];

            if (next == -1) {
                break;
            }

            System.out.print(" -> City " + (next + 1));

            mask = mask | (1 << next);
            current = next;
        }

        System.out.println(" -> City 1");
    }


    public static void bitmaskDP() {

        n = 4;

        distance = new int[][] {

                {0, 10, 15, 20},

                {10, 0, 35, 25},

                {15, 35, 0, 30},

                {20, 25, 30, 0}
        };

        int totalMasks = 1 << n;

        dp = new int[totalMasks][n];
        parent = new int[totalMasks][n];

        for (int i = 0; i < totalMasks; i++) {

            Arrays.fill(dp[i], -1);
            Arrays.fill(parent[i], -1);
        }

        int minimumCost = tsp(1, 0);

        System.out.println("\nBitmask Dynamic Programming");
        System.out.println("----------------------------");

        System.out.println("Number of Cities: " + n);

        System.out.println("\nDistance Matrix:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                System.out.printf("%5d", distance[i][j]);
            }

            System.out.println();
        }

        System.out.println("\nMinimum TSP Cost = " + minimumCost);

        printTSPPath();

        System.out.println("\nTotal States = " + (1 << n));
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("              EXPERIMENT - 6");
        System.out.println(" Sequence Alignment and Bitmask Dynamic DP");
        System.out.println("==============================================");

        // Sequence Alignment

        System.out.println("\n--- SEQUENCE ALIGNMENT ---");

        System.out.print("Enter first sequence: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second sequence: ");
        String s2 = sc.nextLine();

        int match = 2;
        int mismatch = -1;
        int gap = -2;

        sequenceAlignment(
                s1,
                s2,
                match,
                mismatch,
                gap
        );

        // Bitmask DP

        System.out.println("\n--- BITMASK DYNAMIC PROGRAMMING ---");

        bitmaskDP();

        sc.close();
    }
}
