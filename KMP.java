public class KMP{
    public static int[] constlps(String pat, int m){
        int[] lps = new int[m];
        int len = 0;
        lps[0] = 0;
        int i = 1;
        while(i<m){
            if (pat.charAt(i) == pat.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            }
            else{
                if(len!= 0){
                    len = lps[len-1];
                }
                else{
                    lps[i] = 0;
                    i++;
                }
            }
        }
        System.out.println("LPS array constructed:");
        for (i = 0; i < m; i++) {
        System.out.print(lps[i] + " ");
        }
        return lps;
    }
    public static void Search(String txt, String pat){
        int n = txt.length();
        int m = pat.length();
        if (m == 0) {
            System.out.println("Empty pattern!");
            return;
        }
        int[] lps = constlps(pat,m);
        int i = 0;
        int j = 0;
        while(i<n){
            if (txt.charAt(i) == pat.charAt(j)){
                i++;
                j++;
                if (j == m){
                    System.out.println("found at index: "+ (i-m));
                    j = lps[j-1];
                }
            }
            else{
                if(j != 0){
                    j = lps[j-1];
                }
                else{
                    i++;
                }
            }
        }
    }
    public static void main(String[] args) {
        String text = "AAAAAACAAAA";
        String pattern = "AAACAAAA";

        System.out.println("Text   : " + text);
        System.out.println("Pattern: " + pattern);
        System.out.println();

        Search(text, pattern);
    }
}