import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class gen {

    public static boolean solveGreedy(String s, String p) {
        int sIdx = 0, pIdx = 0, starIdx = -1, matchIdx = 0;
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
        while (pIdx < m && p.charAt(pIdx) == '*') pIdx++;
        return pIdx == m;
    }

    public static boolean solveDP(String s, String p) {
        int n = s.length(), m = p.length();
        boolean[] prev = new boolean[m + 1];
        boolean[] curr = new boolean[m + 1];
        prev[0] = true;
        for (int j = 1; j <= m; j++) {
            if (p.charAt(j - 1) == '*') prev[j] = prev[j - 1];
        }
        for (int i = 1; i <= n; i++) {
            curr[0] = false;
            char sc = s.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    curr[j] = curr[j - 1] || prev[j];
                } else if (pc == '?' || pc == sc) {
                    curr[j] = prev[j - 1];
                } else {
                    curr[j] = false;
                }
            }
            boolean[] tmp = prev;
            prev = curr;
            curr = tmp;
        }
        return prev[m];
    }

    private static void validate(int idx, String s, String p) {
        if (s.length() < 1 || s.length() > 5000 || p.length() < 1 || p.length() > 5000) {
            throw new IllegalStateException("Bad len at " + idx);
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 'a' || c > 'z') throw new IllegalStateException("Bad char in S at " + idx);
        }
        for (int i = 0; i < p.length(); i++) {
            char c = p.charAt(i);
            if (!((c >= 'a' && c <= 'z') || c == '?' || c == '*')) {
                throw new IllegalStateException("Bad char in P at " + idx);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, String s, String p) throws IOException {
        validate(idx, s, p);
        boolean ans1 = solveGreedy(s, p);
        boolean ans2 = solveDP(s, p);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + ": greedy=" + ans1 + ", dp=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(s);
            bw.newLine();
            bw.write(p);
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(ans1 ? "YES" : "NO");
            bw.newLine();
        }
    }

    private static String repeat(char c, int cnt) {
        StringBuilder sb = new StringBuilder(cnt);
        for (int i = 0; i < cnt; i++) sb.append(c);
        return sb.toString();
    }

    private static String randStr(Random rand, int len, int alpha) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) sb.append((char) ('a' + rand.nextInt(alpha)));
        return sb.toString();
    }

    private static String mutateToPattern(Random rand, String s, boolean makeValid, int alpha) {
        StringBuilder p = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            int r = rand.nextInt(10);
            if (r < 2) {
                int skip = rand.nextInt(Math.min(20, s.length() - i + 1));
                p.append('*');
                if (rand.nextInt(4) == 0 && p.length() < 4999) p.append('*');
                i += skip;
            } else if (r < 4) {
                p.append('?');
                i++;
            } else {
                p.append(s.charAt(i));
                i++;
            }
        }
        if (rand.nextBoolean() && p.length() < 5000) p.append('*');
        if (p.length() == 0) p.append('*');
        if (p.length() > 5000) p.setLength(5000);
        if (!makeValid) {
            if (p.length() < 5000) p.append((char) ('a' + alpha)); // guaranteed mismatch char outside [0..alpha-1]
            else p.setCharAt(p.length() - 1, (char) ('a' + alpha));
        }
        return p.toString();
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/File Name Pattern Matching/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121805L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, "adceb", "*a*b");
        emit(inDir, outDir, idx++, "acdcb", "a*c?b");
        emit(inDir, outDir, idx++, "abc", "***");

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, "a", "a");
        emit(inDir, outDir, idx++, "a", "b");
        emit(inDir, outDir, idx++, "a", "?");
        emit(inDir, outDir, idx++, "a", "*");
        emit(inDir, outDir, idx++, "a", "**?**");
        emit(inDir, outDir, idx++, "a", "*?*?*");
        emit(inDir, outDir, idx++, "aa", "a");
        emit(inDir, outDir, idx++, "cb", "?a");
        emit(inDir, outDir, idx++, "abefcdgiescdfimde", "ab*cd?i*de");
        emit(inDir, outDir, idx++, "mississippi", "m??*ss*?i*pi");
        emit(inDir, outDir, idx++, "aaaaabbbbb", "*a*b*c*");
        emit(inDir, outDir, idx++, "abcde", "*?*?*?*?*?*");
        emit(inDir, outDir, idx++, "abcde", "*?*?*?*?*?");

        // 16 - 49: Small-to-Medium (|S| = 20 to 1,000)
        for (int i = 0; i < 34; i++) {
            int sLen = 20 + i * 28;
            int alpha = (i % 3 == 0) ? 2 : 5;
            String s = randStr(rand, sLen, alpha);
            boolean valid = (i % 2 == 0);
            String p = mutateToPattern(rand, s, valid, alpha);
            emit(inDir, outDir, idx++, s, p);
        }

        // 50 - 89: Large (|S| = 1,200 to 4,500)
        for (int i = 0; i < 40; i++) {
            int sLen = 1200 + i * 82;
            int alpha = (i % 4 == 0) ? 2 : 10;
            String s = randStr(rand, sLen, alpha);
            boolean valid = (i % 3 != 1);
            String p = mutateToPattern(rand, s, valid, alpha);
            emit(inDir, outDir, idx++, s, p);
        }

        // 90 - 99: Max Constraint Stress Cases (|S|, |P| up to 5000)
        // 90: Backtracking stress YES
        emit(inDir, outDir, idx++, repeat('a', 4999) + "b", "*" + repeat('a', 2000) + "*b");
        // 91: Exponential-backtracking trap NO (|S|=5000, |P|=5000 with many *a*b)
        {
            String s = repeat('a', 4999) + "b";
            StringBuilder p = new StringBuilder();
            for (int i = 0; i < 1250; i++) p.append("*a");
            while (p.length() < 4999) p.append('*');
            p.append('c');
            emit(inDir, outDir, idx++, s, p.toString());
        }
        // 92: |S|=5000, |P|=5000 all '*'
        emit(inDir, outDir, idx++, randStr(rand, 5000, 26), repeat('*', 5000));
        // 93: |S|=5000, |P|=5000 all '?'
        emit(inDir, outDir, idx++, randStr(rand, 5000, 26), repeat('?', 5000));
        // 94: |S|=5000, |P|=5000 exact match
        {
            String s = randStr(rand, 5000, 26);
            emit(inDir, outDir, idx++, s, s);
        }
        // 95: |S|=5000, |P|=5000 exact except middle char
        {
            String s = randStr(rand, 5000, 10);
            StringBuilder p = new StringBuilder(s);
            p.setCharAt(2500, 'z');
            emit(inDir, outDir, idx++, s, p.toString());
        }
        // 96: |S|=1, |P|=5000 all '*' -> YES
        emit(inDir, outDir, idx++, "x", repeat('*', 5000));
        // 97: |S|=1, |P|=5000 ('*' x 4999 + '?') -> YES
        emit(inDir, outDir, idx++, "x", repeat('*', 4999) + "?");
        // 98: |S|=5000, |P|=5000 alternating '*a' x 2500 on all 'a's -> YES
        {
            StringBuilder p = new StringBuilder(5000);
            for (int i = 0; i < 2500; i++) p.append("*a");
            emit(inDir, outDir, idx++, repeat('a', 5000), p.toString());
        }
        // 99: |S|=5000, |P|=5000 worst-case alternating '*a' x 2499 + '*b' on all 'a's -> NO
        {
            StringBuilder p = new StringBuilder(5000);
            for (int i = 0; i < 2499; i++) p.append("*a");
            p.append("*b");
            emit(inDir, outDir, idx++, repeat('a', 5000), p.toString());
        }

        if (idx != 100) throw new IllegalStateException("Count mismatch: " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
