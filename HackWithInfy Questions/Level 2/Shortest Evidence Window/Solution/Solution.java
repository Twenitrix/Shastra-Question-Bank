import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Solution {

    /**
     * Finds the shortest contiguous substring of s containing all characters of t
     * with at least their respective frequencies in t. Breaks ties by earliest start.
     */
    public String shortestEvidenceWindow(String s, String t) {
        if (s == null || t == null || s.isEmpty() || t.isEmpty() || s.length() < t.length()) {
            return "-1";
        }

        int[] need = new int[128];
        int required = 0;
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (need[c] == 0) {
                required++;
            }
            need[c]++;
        }

        int[] window = new int[128];
        int formed = 0;
        int left = 0;
        int bestLen = Integer.MAX_VALUE;
        int bestStart = 0;

        int n = s.length();
        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);
            window[c]++;
            if (need[c] > 0 && window[c] == need[c]) {
                formed++;
            }

            while (formed == required) {
                int currLen = right - left + 1;
                if (currLen < bestLen) {
                    bestLen = currLen;
                    bestStart = left;
                }

                char lc = s.charAt(left);
                window[lc]--;
                if (need[lc] > 0 && window[lc] < need[lc]) {
                    formed--;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "-1" : s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) {
            s = br.readLine();
        }
        String t = br.readLine();
        while (t != null && t.trim().isEmpty()) {
            t = br.readLine();
        }

        if (s == null || t == null) {
            return;
        }

        s = s.trim();
        t = t.trim();

        Solution sol = new Solution();
        String result = sol.shortestEvidenceWindow(s, t);

        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        out.println(result);
        out.flush();
    }
}
