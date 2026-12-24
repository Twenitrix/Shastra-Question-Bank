import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {

    public String alienOrder(String[] words) {
        boolean[] present = new boolean[26];
        int distinct = 0;
        for (String w : words) {
            for (int i = 0; i < w.length(); i++) {
                int c = w.charAt(i) - 'a';
                if (!present[c]) {
                    present[c] = true;
                    distinct++;
                }
            }
        }

        boolean[][] adj = new boolean[26][26];
        int[] indeg = new int[26];

        for (int i = 0; i + 1 < words.length; i++) {
            String a = words[i];
            String b = words[i + 1];
            int minLen = Math.min(a.length(), b.length());
            boolean diff = false;
            for (int j = 0; j < minLen; j++) {
                int u = a.charAt(j) - 'a';
                int v = b.charAt(j) - 'a';
                if (u != v) {
                    if (!adj[u][v]) {
                        adj[u][v] = true;
                        indeg[v]++;
                    }
                    diff = true;
                    break;
                }
            }
            if (!diff && a.length() > b.length()) {
                return "IMPOSSIBLE";
            }
        }

        boolean[] used = new boolean[26];
        StringBuilder sb = new StringBuilder(distinct);
        for (int step = 0; step < distinct; step++) {
            int pick = -1;
            for (int c = 0; c < 26; c++) {
                if (present[c] && !used[c] && indeg[c] == 0) {
                    pick = c;
                    break;
                }
            }
            if (pick == -1) {
                return "IMPOSSIBLE";
            }
            used[pick] = true;
            sb.append((char) ('a' + pick));
            for (int nxt = 0; nxt < 26; nxt++) {
                if (adj[pick][nxt]) {
                    indeg[nxt]--;
                }
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in), 1 << 16);
        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        if (line == null) return;

        int n = Integer.parseInt(line.trim());
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            String w = br.readLine();
            while (w != null && w.trim().isEmpty()) {
                w = br.readLine();
            }
            words[i] = (w == null) ? "" : w.trim();
        }

        System.out.println(new Solution().alienOrder(words));
    }
}
