
import java.util.*;

public class Experiment5 {

    // Wagner-Fischer Algorithm
    // Computes the minimum edit distance between two strings
    public static int editDistance(String str1, String str2) {

        int m = str1.length();
        int n = str2.length();

        int[][] dp = new int[m + 1][n + 1];

        // Convert empty str1 to str2
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        // Convert str1 to empty str2
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        // Fill the DP table
        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {

                    // Characters are equal
                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    // Minimum of:
                    // 1. Insertion
                    // 2. Deletion
                    // 3. Replacement

                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j],                 // Deletion
                            Math.min(
                                    dp[i][j - 1],        // Insertion
                                    dp[i - 1][j - 1]     // Replacement
                            )
                    );
                }
            }
        }

        return dp[m][n];
    }

    // Fuzzy search using edit distance
    public static void fuzzySearch(String query, String[] words, int threshold) {

        System.out.println("\nFuzzy Search");
        System.out.println("Query: " + query);
        System.out.println("Allowed edit distance: " + threshold);

        boolean found = false;

        for (String word : words) {

            int distance = editDistance(
                    query.toLowerCase(),
                    word.toLowerCase()
            );

            System.out.println(
                    "Distance between \"" + query +
                    "\" and \"" + word +
                    "\" = " + distance
            );

            if (distance <= threshold) {

                System.out.println("  -> Match: " + word);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No fuzzy matches found.");
        }
    }

    // Display the complete DP table
    public static void displayTable(String str1, String str2) {

        int m = str1.length();
        int n = str2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1];

                } else {

                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j],
                            Math.min(
                                    dp[i][j - 1],
                                    dp[i - 1][j - 1]
                            )
                    );
                }
            }
        }

        System.out.println("\nWagner-Fischer DP Table:");

        System.out.print("    ");

        for (int j = 0; j <= n; j++) {
            if (j == 0)
                System.out.print("  ");
            else
                System.out.print(str2.charAt(j - 1) + " ");
        }

        System.out.println();

        for (int i = 0; i <= m; i++) {

            if (i == 0)
                System.out.print("  ");
            else
                System.out.print(str1.charAt(i - 1) + " ");

            for (int j = 0; j <= n; j++) {

                System.out.print(dp[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("       EXPERIMENT - 5");
        System.out.println(" Edit Distance and Fuzzy Search");
        System.out.println("   Wagner-Fischer Algorithm");
        System.out.println("======================================");

        System.out.print("\nEnter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        int distance = editDistance(str1, str2);

        System.out.println("\nEdit Distance = " + distance);

        displayTable(str1, str2);

        String[] dictionary = {
                "algorithm",
                "algorithms",
                "algebra",
                "programming",
                "program",
                "dynamic",
                "database",
                "computer",
                "science",
                "search"
        };

        System.out.println("\n--------------------------------------");
        System.out.println("Fuzzy Search Example");
        System.out.println("--------------------------------------");

        System.out.print("Enter search word: ");
        String query = sc.nextLine();

        System.out.print("Enter maximum allowed edit distance: ");
        int threshold = sc.nextInt();

        fuzzySearch(query, dictionary, threshold);

        sc.close();
    }
}
