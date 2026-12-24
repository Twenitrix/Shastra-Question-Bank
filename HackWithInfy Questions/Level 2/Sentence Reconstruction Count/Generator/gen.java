import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;

public class gen {

    private static final int MOD = 1_000_000_007;

    public static int solveAC(String s, String[] words) {
        int totalLen = 1;
        for (String w : words) totalLen += w.length();

        int[][] next = new int[totalLen][26];
        int[] fail = new int[totalLen];
        int[] exit = new int[totalLen];
        int[] wordLen = new int[totalLen];
        int nodeCount = 1;

        for (String w : words) {
            int curr = 0;
            for (int i = 0; i < w.length(); i++) {
                int c = w.charAt(i) - 'a';
                if (next[curr][c] == 0) next[curr][c] = nodeCount++;
                curr = next[curr][c];
            }
            wordLen[curr] = w.length();
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int c = 0; c < 26; c++) {
            int v = next[0][c];
            if (v != 0) q.offer(v);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int c = 0; c < 26; c++) {
                int v = next[u][c];
                if (v != 0) {
                    int f = next[fail[u]][c];
                    fail[v] = f;
                    exit[v] = (wordLen[f] > 0) ? f : exit[f];
                    q.offer(v);
                } else {
                    next[u][c] = next[fail[u]][c];
                }
            }
        }

        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        int state = 0;
        for (int i = 1; i <= n; i++) {
            state = next[state][s.charAt(i - 1) - 'a'];
            long ways = 0;
            for (int u = (wordLen[state] > 0) ? state : exit[state]; u != 0; u = exit[u]) {
                ways += dp[i - wordLen[u]];
            }
            dp[i] = (int) (ways % MOD);
        }
        return dp[n];
    }

    public static int solveHashLengths(String s, String[] words) {
        Map<Integer, Set<String>> byLen = new HashMap<>();
        for (String w : words) {
            byLen.computeIfAbsent(w.length(), k -> new HashSet<>()).add(w);
        }
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            long ways = 0;
            for (Map.Entry<Integer, Set<String>> entry : byLen.entrySet()) {
                int len = entry.getKey();
                if (len <= i && dp[i - len] != 0) {
                    if (entry.getValue().contains(s.substring(i - len, i))) {
                        ways += dp[i - len];
                    }
                }
            }
            dp[i] = (int) (ways % MOD);
        }
        return dp[n];
    }

    private static void validate(int idx, String s, String[] words) {
        if (s.length() < 1 || s.length() > 100_000) throw new IllegalStateException("Bad |S| at " + idx);
        if (words.length < 1 || words.length > 10_000) throw new IllegalStateException("Bad N at " + idx);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 'a' || c > 'z') throw new IllegalStateException("Bad char in S at " + idx);
        }
        Set<String> seen = new HashSet<>();
        int sumLen = 0;
        for (String w : words) {
            if (w.isEmpty()) throw new IllegalStateException("Empty word at " + idx);
            if (!seen.add(w)) throw new IllegalStateException("Duplicate word at " + idx + ": " + w);
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                if (c < 'a' || c > 'z') throw new IllegalStateException("Bad char in word at " + idx);
            }
            sumLen += w.length();
        }
        if (sumLen > 100_000) throw new IllegalStateException("Total word len > 10^5 at " + idx + ": " + sumLen);
    }

    private static void emit(File inDir, File outDir, int idx, String s, String[] words, boolean crossCheckHash) throws IOException {
        validate(idx, s, words);
        int ans = solveAC(s, words);
        if (crossCheckHash) {
            int ans2 = solveHashLengths(s, words);
            if (ans != ans2) throw new IllegalStateException("Mismatch at " + idx + ": AC=" + ans + ", Hash=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(s);
            bw.newLine();
            bw.write(Integer.toString(words.length));
            bw.newLine();
            for (int i = 0; i < words.length; i++) {
                if (i > 0) bw.write(' ');
                bw.write(words[i]);
            }
            bw.newLine();
        }

        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans));
            bw.newLine();
        }
    }

    private static String repeat(char c, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) sb.append(c);
        return sb.toString();
    }

    private static String randWord(Random rand, int len, int alphaSize) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) sb.append((char) ('a' + rand.nextInt(alphaSize)));
        return sb.toString();
    }

    private static String[] makePartitionedCase(Random rand, int sLen, int targetWords, int maxWordLen, int alphaSize, boolean breakLast, StringBuilder outS) {
        Set<String> dict = new LinkedHashSet<>();
        int sumLen = 0;
        StringBuilder s = new StringBuilder(sLen);
        // Generate segments from small pool of generated words so S is reconstructible with overlaps
        String[] pool = new String[Math.min(targetWords, 200)];
        int poolCnt = 0;
        while (poolCnt < pool.length && dict.size() < 10_000) {
            int wl = 1 + rand.nextInt(maxWordLen);
            if (sumLen + wl > 99_000) break;
            String w = randWord(rand, wl, alphaSize);
            if (dict.add(w)) {
                pool[poolCnt++] = w;
                sumLen += wl;
            }
        }
        while (s.length() < sLen) {
            String pick = pool[rand.nextInt(poolCnt)];
            if (s.length() + pick.length() <= sLen) {
                s.append(pick);
            } else {
                int rem = sLen - s.length();
                String tail = randWord(rand, rem, alphaSize);
                if (!breakLast && sumLen + rem <= 100_000 && dict.size() < 10_000) {
                    if (dict.add(tail)) sumLen += rem;
                } else if (breakLast) {
                    tail = repeat('z', rem);
                    dict.remove(tail);
                }
                s.append(tail);
            }
        }
        // Add extra distractor words while staying within N <= 10^4 and sumLen <= 10^5
        int attempts = 0;
        while (dict.size() < targetWords && sumLen + 5 <= 100_000 && attempts < 50_000) {
            attempts++;
            int wl = 1 + rand.nextInt(Math.min(maxWordLen, 20));
            if (sumLen + wl > 100_000) break;
            String w = randWord(rand, wl, Math.max(alphaSize, 6));
            if (dict.add(w)) sumLen += wl;
        }
        outS.setLength(0);
        outS.append(s);
        return dict.toArray(new String[0]);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Sentence Reconstruction Count/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121804L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, "catsanddog", new String[]{"cat", "cats", "and", "sand", "dog"}, true);
        emit(inDir, outDir, idx++, "aaaa", new String[]{"a", "aa"}, true);
        emit(inDir, outDir, idx++, "abc", new String[]{"d"}, true);

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, "a", new String[]{"a"}, true);
        emit(inDir, outDir, idx++, "a", new String[]{"b"}, true);
        emit(inDir, outDir, idx++, "ab", new String[]{"a", "b", "ab"}, true);
        emit(inDir, outDir, idx++, "pineapplepenapple", new String[]{"apple", "pen", "applepen", "pine", "pineapple"}, true);
        emit(inDir, outDir, idx++, "aaaaaaaaaaaaaaaaaaaa", new String[]{"a", "aa", "aaa", "aaaa", "aaaaa"}, true);
        emit(inDir, outDir, idx++, "aaaaaaaaaaaaaaaaaaab", new String[]{"a", "aa", "aaa", "aaaa"}, true);
        emit(inDir, outDir, idx++, "abababab", new String[]{"a", "b", "ab", "ba", "aba", "bab"}, true);
        emit(inDir, outDir, idx++, "z", new String[]{"z", "zz", "zzz"}, true);
        emit(inDir, outDir, idx++, "aaaaa", new String[]{"a", "aa", "aaa", "aaaa", "aaaaa"}, true);
        emit(inDir, outDir, idx++, "codeforces", new String[]{"code", "force", "forces"}, true);
        emit(inDir, outDir, idx++, "aaaaab", new String[]{"a", "aa", "b", "ab", "aab"}, true);
        emit(inDir, outDir, idx++, "ababababababab", new String[]{"ab", "abab", "ababab"}, true);
        emit(inDir, outDir, idx++, "abcdefghijklmnopqrstuvwxyz", new String[]{"abcde", "fghij", "klmno", "pqrst", "uvwxyz", "abcdefghij", "klmnopqrst"}, true);

        // 16 - 39: Small-to-Medium Cases (|S| = 30 to 5,000)
        int[] medLens = {30, 50, 80, 100, 150, 200, 300, 450, 600, 800, 1000, 1200, 1500, 1800, 2000, 2500, 3000, 3500, 4000, 4200, 4500, 4700, 4900, 5000};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < medLens.length; i++) {
            int sLen = medLens[i];
            if (i % 6 == 0) {
                // Fibonacci / Tribonacci modulo growth
                int k = 2 + (i % 10);
                String[] w = new String[k];
                for (int j = 0; j < k; j++) w[j] = repeat('a', j + 1);
                emit(inDir, outDir, idx++, repeat('a', sLen), w, true);
            } else {
                boolean brk = (i % 5 == 4);
                String[] w = makePartitionedCase(rand, sLen, 50 + i * 20, 15, (i % 2 == 0) ? 2 : 5, brk, sb);
                emit(inDir, outDir, idx++, sb.toString(), w, true);
            }
        }

        // 40 - 69: Medium-to-Large Cases (|S| = 8,000 to 60,000)
        for (int i = 0; i < 30; i++) {
            int sLen = 8000 + i * 1750;
            if (i % 5 == 0) {
                int k = 15 + (i % 25);
                String[] w = new String[k];
                for (int j = 0; j < k; j++) w[j] = repeat('a', j + 1);
                emit(inDir, outDir, idx++, repeat('a', sLen), w, false);
            } else {
                boolean brk = (i % 7 == 6);
                String[] w = makePartitionedCase(rand, sLen, 500 + i * 150, 25, (i % 3 == 0) ? 2 : 4, brk, sb);
                emit(inDir, outDir, idx++, sb.toString(), w, false);
            }
        }

        // 70 - 89: Large Cases (|S| = 65,000 to 95,000)
        for (int i = 0; i < 20; i++) {
            int sLen = 65000 + i * 1500;
            if (i % 4 == 0) {
                int k = 50 + i * 5;
                String[] w = new String[k];
                for (int j = 0; j < k; j++) w[j] = repeat('b', j + 1);
                emit(inDir, outDir, idx++, repeat('b', sLen), w, false);
            } else {
                boolean brk = (i % 6 == 5);
                String[] w = makePartitionedCase(rand, sLen, 3000 + i * 250, 20, (i % 2 == 0) ? 3 : 6, brk, sb);
                emit(inDir, outDir, idx++, sb.toString(), w, false);
            }
        }

        // 90 - 99: Max Constraint Stress Cases (|S| = 100,000, N up to 10,000, sumLen up to 100,000)
        // 90: Max |S| = 100,000, N = 446 ("a".."a"*446, sumLen = 99,681) -> worst-case dense overlap
        {
            int k = 446;
            String[] w = new String[k];
            for (int j = 0; j < k; j++) w[j] = repeat('a', j + 1);
            emit(inDir, outDir, idx++, repeat('a', 100_000), w, false);
        }
        // 91: Max |S| = 100,000, 1 word of length 100,000 -> 1
        emit(inDir, outDir, idx++, repeat('a', 100_000), new String[]{repeat('a', 100_000)}, false);
        // 92: Max |S| = 100,000, N = 10,000 distinct words of length 10 -> total length = 100,000
        {
            Set<String> dict = new LinkedHashSet<>();
            while (dict.size() < 10_000) dict.add(randWord(rand, 10, 4));
            String[] w = dict.toArray(new String[0]);
            StringBuilder s = new StringBuilder(100_000);
            for (int j = 0; j < 10_000; j++) s.append(w[rand.nextInt(10_000)]);
            emit(inDir, outDir, idx++, s.toString(), w, false);
        }
        // 93: Max |S| = 100,000, impossible at very last character (sumLen <= 10^5)
        {
            String[] w = {"a", "aa", "aaa", "aaaa", "aaaaa"};
            emit(inDir, outDir, idx++, repeat('a', 99_999) + "b", w, false);
        }
        // 94: Max |S| = 100,000, 1 word "a" + many long distractors
        {
            Set<String> dict = new LinkedHashSet<>();
            dict.add("a");
            int sumLen = 1;
            while (dict.size() < 5000 && sumLen + 19 <= 100_000) {
                if (dict.add(randWord(rand, 19, 26))) sumLen += 19;
            }
            emit(inDir, outDir, idx++, repeat('a', 100_000), dict.toArray(new String[0]), false);
        }
        // 95 - 99: Varied max stress |S| = 100,000 with heavy overlaps and large N
        for (int i = 0; i < 5; i++) {
            boolean brk = (i == 4);
            String[] w = makePartitionedCase(rand, 100_000, 8000 + i * 400, 12, 2 + (i % 3), brk, sb);
            emit(inDir, outDir, idx++, sb.toString(), w, false);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
