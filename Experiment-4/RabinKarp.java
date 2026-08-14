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

public class RabinKarp {

    static ArrayList<Integer> search(String text, String pattern) {

        ArrayList<Integer> positions = new ArrayList<>();

        text = text.toLowerCase();
        pattern = pattern.toLowerCase();

        int n = text.length();
        int m = pattern.length();

        if (m > n) {
            return positions;
        }

        int prime = 101;
        int base = 256;

        int patternHash = 0;
        int textHash = 0;
        int h = 1;

        // base^(m-1) % prime
        for (int i = 0; i < m - 1; i++) {
            h = (h * base) % prime;
        }

        // Calculate initial hashes
        for (int i = 0; i < m; i++) {

            patternHash =
                    (base * patternHash + pattern.charAt(i))
                    % prime;

            textHash =
                    (base * textHash + text.charAt(i))
                    % prime;
        }

        for (int i = 0; i <= n - m; i++) {

            // If hash values match, compare characters
            if (patternHash == textHash) {

                boolean match = true;

                for (int j = 0; j < m; j++) {

                    if (text.charAt(i + j)
                            != pattern.charAt(j)) {

                        match = false;
                        break;
                    }
                }

                if (match) {
                    positions.add(i);
                }
            }

            // Calculate next window hash
            if (i < n - m) {

                textHash =
                        (base *
                        (textHash - text.charAt(i) * h)
                        + text.charAt(i + m))
                        % prime;

                if (textHash < 0) {
                    textHash += prime;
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
                System.out.println(
                        "Cannot read file : " + fileName);
            }
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("=====================================");
        System.out.println("     TEXTHACK RABIN-KARP SEARCH");
        System.out.println("=====================================");

        System.out.print("Enter keyword to search : ");
        String pattern = sc.nextLine();

        System.out.println();
        System.out.println("=====================================");
        System.out.println("       RABIN-KARP PATTERN SEARCH");
        System.out.println("=====================================");

        for (Article article : repository) {

            ArrayList<Integer> result =
                    search(article.content, pattern);

            if (!result.isEmpty()) {

                System.out.println(
                        "Article ID : " + article.id);

                System.out.println(
                        "Title : " + article.title);

                for (int position : result) {

                    System.out.println(
                            "Pattern found at position : "
                            + position);
                }

                System.out.println(
                        "Total occurrences : "
                        + result.size());

                System.out.println(
                        "----------------------------------------");
            }
        }

        sc.close();
    }
}
