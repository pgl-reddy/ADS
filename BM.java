import java.util.*;
public class BM {
    private static final int ALPHABET_SIZE = 256;
    private static int[] buildBadCharTable(String pat) {
        int[] badChar = new int[ALPHABET_SIZE];
        Arrays.fill(badChar, -1);

        for (int i = 0; i < pat.length(); i++) {
            badChar[pat.charAt(i)] = i;
        }
        return badChar;
    }
    public static void Search(String txt, String pat) {
        int n = txt.length();
        int m = pat.length();
        if (m == 0) {
            System.out.println("Empty pattern!");
            return;
        }
        int[] badChar = buildBadCharTable(pat);
        int shift = 0;
        boolean found = false;
        while (shift <= (n - m)) {
            int j = m - 1;
            while (j >= 0 && pat.charAt(j) == txt.charAt(shift + j)) {
                j--;
            }
            if (j < 0) {
                System.out.println("Pattern found at index " + shift);
                found = true;
                shift += (shift + m < n) ? m - badChar[txt.charAt(shift + m)] : 1;
            } else {
                shift += Math.max(1, j - badChar[txt.charAt(shift + j)]);
            }
        }
        if (!found) {
            System.out.println("No match found.");
        }
    }
    public static void main(String[] args) {
        String text = "TEXT IS A TEXT";
        String pattern = "TEXT";

        System.out.println("Text   : " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println();

        Search(text, pattern);
    }
}
