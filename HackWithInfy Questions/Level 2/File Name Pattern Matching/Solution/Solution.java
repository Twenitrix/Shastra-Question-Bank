import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {

    public boolean isMatch(String s, String p) {
        int sIdx = 0, pIdx = 0;
        int starIdx = -1, matchIdx = 0;
        int n = s.length(), m = p.length();

        while (sIdx < n) {
            if (pIdx < m && (p.charAt(pIdx) == '?' || p.charAt(pIdx) == s.charAt(sIdx))) {
                sIdx++;
                pIdx++;
            } else if (pIdx < m && p.charAt(pIdx) == '*') {
                starIdx = pIdx;
                matchIdx = sIdx;
                pIdx++;
            } else if (starIdx != -1) {
                pIdx = starIdx + 1;
                matchIdx++;
                sIdx = matchIdx;
            } else {
                return false;
            }
        }

        while (pIdx < m && p.charAt(pIdx) == '*') {
            pIdx++;
        }

        return pIdx == m;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in), 1 << 14);
        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) s = br.readLine();
        String p = br.readLine();
        while (p != null && p.trim().isEmpty()) p = br.readLine();
        if (s == null || p == null) return;

        System.out.println(new Solution().isMatch(s.trim(), p.trim()) ? "YES" : "NO");
    }
}
