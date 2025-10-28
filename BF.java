public class BF {
    public static void find(String txt, String pat) {
        if (txt == null || pat == null) {
            System.out.println("Text or pattern is null.");
            return;
        }
        int n = txt.length();
        int m = pat.length();
        if (m > n) {
            System.out.println("No matches (pattern longer than text).");
            return;
        }
        boolean foundAny = false;
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && txt.charAt(i + j) == pat.charAt(j)) {
                j++;
            }
            if (j == m) {
                System.out.println("Pattern found at index: " + i);
                foundAny = true;
            }
        }
        if (!foundAny) {
            System.out.println("No occurrences found.");
        }
    }
    public static void main(String[] args) {
        String text = "ABABDABACDABABCABAB";
        String pattern = "ABABCABAB";

        System.out.println("Text   : " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println();
        find(text, pattern);
    }
}

