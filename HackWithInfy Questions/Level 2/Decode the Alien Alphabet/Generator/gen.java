import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Random;

public class gen {

    public static String solveScan(String[] words) {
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
            String a = words[i], b = words[i + 1];
            int minLen = Math.min(a.length(), b.length());
            boolean diff = false;
            for (int j = 0; j < minLen; j++) {
                int u = a.charAt(j) - 'a', v = b.charAt(j) - 'a';
                if (u != v) {
                    if (!adj[u][v]) {
                        adj[u][v] = true;
                        indeg[v]++;
                    }
                    diff = true;
                    break;
                }
            }
            if (!diff && a.length() > b.length()) return "IMPOSSIBLE";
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
            if (pick == -1) return "IMPOSSIBLE";
            used[pick] = true;
            sb.append((char) ('a' + pick));
            for (int nxt = 0; nxt < 26; nxt++) {
                if (adj[pick][nxt]) indeg[nxt]--;
            }
        }
        return sb.toString();
    }

    public static String solvePQ(String[] words) {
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
            String a = words[i], b = words[i + 1];
            int minLen = Math.min(a.length(), b.length());
            boolean diff = false;
            for (int j = 0; j < minLen; j++) {
                int u = a.charAt(j) - 'a', v = b.charAt(j) - 'a';
                if (u != v) {
                    if (!adj[u][v]) {
                        adj[u][v] = true;
                        indeg[v]++;
                    }
                    diff = true;
                    break;
                }
            }
            if (!diff && a.length() > b.length()) return "IMPOSSIBLE";
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int c = 0; c < 26; c++) {
            if (present[c] && indeg[c] == 0) pq.offer(c);
        }
        StringBuilder sb = new StringBuilder(distinct);
        while (!pq.isEmpty()) {
            int u = pq.poll();
            sb.append((char) ('a' + u));
            for (int v = 0; v < 26; v++) {
                if (adj[u][v] && --indeg[v] == 0) pq.offer(v);
            }
        }
        return sb.length() == distinct ? sb.toString() : "IMPOSSIBLE";
    }

    private static void validate(int idx, String[] words) {
        if (words.length < 1 || words.length > 10_000) throw new IllegalStateException("Bad N at " + idx);
        int sum = 0;
        for (String w : words) {
            if (w.isEmpty()) throw new IllegalStateException("Empty word at " + idx);
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                if (c < 'a' || c > 'z') throw new IllegalStateException("Bad char at " + idx);
            }
            sum += w.length();
        }
        if (sum > 100_000) throw new IllegalStateException("Total len > 10^5 at " + idx + ": " + sum);
    }

    private static void emit(File inDir, File outDir, int idx, String[] words) throws IOException {
        validate(idx, words);
        String ans1 = solveScan(words);
        String ans2 = solvePQ(words);
        if (!ans1.equals(ans2)) {
            throw new IllegalStateException("Mismatch at " + idx + ": scan=" + ans1 + ", pq=" + ans2);
        }

        // Verify valid order property if not IMPOSSIBLE
        if (!ans1.equals("IMPOSSIBLE")) {
            int[] rank = new int[26];
            Arrays.fill(rank, -1);
            for (int i = 0; i < ans1.length(); i++) rank[ans1.charAt(i) - 'a'] = i;
            for (int i = 0; i + 1 < words.length; i++) {
                if (compareAlien(words[i], words[i + 1], rank) > 0) {
                    throw new IllegalStateException("Invalid order produced at " + idx);
                }
            }
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(Integer.toString(words.length));
            bw.newLine();
            for (String w : words) {
                bw.write(w);
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(ans1);
            bw.newLine();
        }
    }

    private static int compareAlien(String a, String b, int[] rank) {
        int minLen = Math.min(a.length(), b.length());
        for (int i = 0; i < minLen; i++) {
            int r1 = rank[a.charAt(i) - 'a'];
            int r2 = rank[b.charAt(i) - 'a'];
            if (r1 != r2) return Integer.compare(r1, r2);
        }
        return Integer.compare(a.length(), b.length());
    }

    private static String[] makeAlienDictionary(Random rand, int n, int maxWordLen, int alphaSize, int mode) {
        // Pick a random permutation of alphaSize letters (from 'a'.. or full 26)
        char[] alpha = new char[alphaSize];
        boolean[] picked = new boolean[26];
        int cnt = 0;
        while (cnt < alphaSize) {
            int c = rand.nextInt(26);
            if (!picked[c]) {
                picked[c] = true;
                alpha[cnt++] = (char) ('a' + c);
            }
        }
        int[] rank = new int[26];
        Arrays.fill(rank, -1);
        for (int i = 0; i < alphaSize; i++) rank[alpha[i] - 'a'] = i;

        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            int len = 1 + rand.nextInt(maxWordLen);
            StringBuilder sb = new StringBuilder(len);
            for (int j = 0; j < len; j++) sb.append(alpha[rand.nextInt(alphaSize)]);
            words[i] = sb.toString();
        }
        Arrays.sort(words, (a, b) -> compareAlien(a, b, rank));

        if (mode == 1 && n >= 2) {
            // Prefix violation: put longer word before its prefix
            int p = rand.nextInt(n - 1);
            words[p] = words[p + 1] + alpha[0];
        } else if (mode == 2 && n >= 3) {
            // Contradictory cycle: swap two distinct words far apart
            String tmp = words[0];
            words[0] = words[n - 1];
            words[n - 1] = tmp;
        }
        return words;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Decode the Alien Alphabet/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121813L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new String[]{"wrt", "wrf", "er", "ett", "rftt"});
        emit(inDir, outDir, idx++, new String[]{"abc", "ab"});
        emit(inDir, outDir, idx++, new String[]{"z", "x", "z"});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, new String[]{"a"});
        emit(inDir, outDir, idx++, new String[]{"zyx"}); // tie-break -> "xyz"
        emit(inDir, outDir, idx++, new String[]{"z", "x"}); // "zx"
        emit(inDir, outDir, idx++, new String[]{"ab", "ab"}); // identical words -> "ab"
        emit(inDir, outDir, idx++, new String[]{"ca", "cb"}); // a->b, c free -> "acb"
        emit(inDir, outDir, idx++, new String[]{"za", "zb", "c"}); // a->b, z->c => "azbc"
        emit(inDir, outDir, idx++, new String[]{"aa", "a"}); // prefix violation -> IMPOSSIBLE
        emit(inDir, outDir, idx++, new String[]{"ac", "ab", "zc", "zb"}); // b after c, a before z => multiple orders -> "aczb"? wait: c->b, a->z => "aczb"
        emit(inDir, outDir, idx++, new String[]{"baa", "abcd", "abca", "cab", "cad"}); // standard GeeksforGeeks 5-letter test -> "bdac"
        emit(inDir, outDir, idx++, new String[]{"caa", "aaa", "aab"}); // "cab"
        emit(inDir, outDir, idx++, new String[]{"x", "y", "z", "x"}); // cycle -> IMPOSSIBLE
        emit(inDir, outDir, idx++, new String[]{"ab", "ac", "ba", "bc", "ca", "cb"}); // full alphabet order
        emit(inDir, outDir, idx++, new String[]{"d", "c", "b", "a", "dcba"}); // tie-breaks on edges

        // 16 - 59: Small & Medium (N = 10 to 2,000)
        for (int i = 0; i < 44; i++) {
            int n = 10 + i * 45;
            int alphaSize = Math.min(26, 2 + (i % 25));
            int mode = (i % 7 == 5) ? 1 : ((i % 7 == 6) ? 2 : 0);
            emit(inDir, outDir, idx++, makeAlienDictionary(rand, n, 12, alphaSize, mode));
        }

        // 60 - 89: Large (N = 2,500 to 9,000, total length up to 80,000)
        for (int i = 0; i < 30; i++) {
            int n = 2500 + i * 220;
            int alphaSize = Math.min(26, 5 + (i % 22));
            int maxWL = Math.max(2, Math.min(12, 85_000 / n));
            int mode = (i % 6 == 4) ? 1 : ((i % 6 == 5) ? 2 : 0);
            emit(inDir, outDir, idx++, makeAlienDictionary(rand, n, maxWL, alphaSize, mode));
        }

        // 90 - 99: Max Constraint Stress Cases (N up to 10^4, total length up to 10^5)
        // 90: N=10,000, 26-letter unique total order, avg word len ~10 (total ~100k)
        {
            String[] w = makeAlienDictionary(rand, 10_000, 10, 26, 0);
            // Force total len <= 100k cleanly (max len 10 * 10000 = 100,000)
            emit(inDir, outDir, idx++, w);
        }
        // 91: N=10,000, prefix violation at very end (word 9998 vs 9999)
        {
            String[] w = makeAlienDictionary(rand, 10_000, 9, 26, 0);
            w[9998] = w[9999] + "z";
            emit(inDir, outDir, idx++, w);
        }
        // 92: N=10,000, cycle at very end
        emit(inDir, outDir, idx++, makeAlienDictionary(rand, 10_000, 9, 26, 2));
        // 93: N=1, 1 giant word of length 100,000 using all 26 letters
        {
            StringBuilder sb = new StringBuilder(100_000);
            for (int i = 0; i < 100_000; i++) sb.append((char) ('z' - (i % 26)));
            emit(inDir, outDir, idx++, new String[]{sb.toString()});
        }
        // 94: N=2, two words of length 50,000 differing only at the last character!
        {
            StringBuilder a = new StringBuilder(50_000);
            for (int i = 0; i < 49_999; i++) a.append('a');
            String s1 = a.toString() + 'z';
            String s2 = a.toString() + 'b';
            emit(inDir, outDir, idx++, new String[]{s1, s2}); // z -> b, a present => "azb"
        }
        // 95: N=2, prefix violation on length 50,000 vs 49,999
        {
            StringBuilder a = new StringBuilder(50_000);
            for (int i = 0; i < 50_000; i++) a.append('a');
            String s1 = a.toString();
            String s2 = s1.substring(0, 49_999);
            emit(inDir, outDir, idx++, new String[]{s1, s2});
        }
        // 96 - 99: N=10,000 varied alphabet sizes & constraints
        for (int i = 0; i < 4; i++) {
            int alpha = (i == 0) ? 2 : (i == 1 ? 10 : 26);
            emit(inDir, outDir, idx++, makeAlienDictionary(rand, 10_000, 9, alpha, 0));
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
