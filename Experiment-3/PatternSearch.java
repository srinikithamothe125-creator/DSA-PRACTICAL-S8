import java.io.*;
import java.util.*;

class Article {

    int id;
    String title;
    String content;

    Article(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }
}

public class PatternSearch {

    // Naive Pattern Matching
    static ArrayList<Integer> naiveSearch(String text, String pattern) {

        ArrayList<Integer> positions = new ArrayList<>();

        int n = text.length();
        int m = pattern.length();

        for (int i = 0; i <= n - m; i++) {

            int j = 0;

            while (j < m &&
                    Character.toLowerCase(text.charAt(i + j))
                    == Character.toLowerCase(pattern.charAt(j))) {
                j++;
            }

            if (j == m) {
                positions.add(i);
            }
        }

        return positions;
    }

    // Build LPS array for KMP
    static int[] buildLPS(String pattern) {

        int[] lps = new int[pattern.length()];

        int len = 0;
        int i = 1;

        while (i < pattern.length()) {

            if (Character.toLowerCase(pattern.charAt(i))
                    == Character.toLowerCase(pattern.charAt(len))) {

                lps[i] = ++len;
                i++;

            } else {

                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    // KMP Pattern Matching
    static ArrayList<Integer> kmpSearch(String text, String pattern) {

        ArrayList<Integer> positions = new ArrayList<>();

        int[] lps = buildLPS(pattern);

        int i = 0;
        int j = 0;

        while (i < text.length()) {

            if (Character.toLowerCase(text.charAt(i))
                    == Character.toLowerCase(pattern.charAt(j))) {

                i++;
                j++;

                if (j == pattern.length()) {

                    positions.add(i - j);

                    j = lps[j - 1];
                }

            } else {

                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return positions;
    }

    public static void main(String[] args) {

        ArrayList<Article> repository = new ArrayList<>();

        String[] files = {"a1.txt", "a2.txt", "a3.txt"};

        int id = 101;

        for (String fileName : files) {

            try {

                BufferedReader br = new BufferedReader(
                        new FileReader("corpus/" + fileName));

                String title = br.readLine();

                br.readLine();

                StringBuilder content = new StringBuilder();

                String line;

                while ((line = br.readLine()) != null) {
                    content.append(line).append(" ");
                }

                repository.add(
                        new Article(
                                id,
                                title,
                                content.toString().trim()));

                id++;

                br.close();

            } catch (IOException e) {
                System.out.println("Cannot read file : " + fileName);
            }
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("=====================================");
        System.out.println("      TEXTHACK PATTERN SEARCH");
        System.out.println("=====================================");

        System.out.print("Enter keyword to search : ");
        String pattern = sc.nextLine();

        System.out.println();

        // NAIVE
        System.out.println("=====================================");
        System.out.println("       NAIVE PATTERN MATCHING");
        System.out.println("=====================================");

        for (Article article : repository) {

            ArrayList<Integer> result =
                    naiveSearch(article.content, pattern);

            if (!result.isEmpty()) {

                System.out.println("Article ID : " + article.id);
                System.out.println("Title : " + article.title);

                for (int position : result) {
                    System.out.println(
                            "Pattern found at position : " + position);
                }

                System.out.println(
                        "Total occurrences : " + result.size());
            }
        }

        // KMP
        System.out.println();
        System.out.println("=====================================");
        System.out.println("          KMP PATTERN MATCHING");
        System.out.println("=====================================");

        for (Article article : repository) {

            ArrayList<Integer> result =
                    kmpSearch(article.content, pattern);

            if (!result.isEmpty()) {

                System.out.println("Article ID : " + article.id);
                System.out.println("Title : " + article.title);

                for (int position : result) {
                    System.out.println(
                            "Pattern found at position : " + position);
                }

                System.out.println(
                        "Total occurrences : " + result.size());
            }
        }

        sc.close();
    }
}
