import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final int MAX_SUM = 200_000;
    private static final int MAX_T = 10_000;

    private static int solve(String s) {
        boolean[] seen = new boolean[26];
        int kept = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            if (seen[c]) {
                kept += 2;
                Arrays.fill(seen, false);
            } else {
                seen[c] = true;
            }
        }
        return s.length() - kept;
    }

    private static String randomStr(Random rng, int len, int alpha) {
        char[] arr = new char[len];
        for (int i = 0; i < len; i++) {
            arr[i] = (char) ('a' + rng.nextInt(alpha));
        }
        return new String(arr);
    }

    private static String repeatStr(String unit, int targetLen) {
        StringBuilder sb = new StringBuilder(targetLen);
        while (sb.length() + unit.length() <= targetLen) {
            sb.append(unit);
        }
        if (sb.length() < targetLen) {
            sb.append(unit, 0, targetLen - sb.length());
        }
        return sb.toString();
    }

    private static void writeCase(File inDir, File outDir, int idx, String[] cases) throws IOException {
        String name = String.format("%02d.txt", idx);
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + name)), 1 << 16)) {
            bos.write((cases.length + "\n").getBytes(StandardCharsets.US_ASCII));
            for (String s : cases) {
                bos.write(s.getBytes(StandardCharsets.US_ASCII));
                bos.write('\n');
            }
        }
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + name)), 1 << 16)) {
            for (String s : cases) {
                bos.write((solve(s) + "\n").getBytes(StandardCharsets.US_ASCII));
            }
        }
    }

    public static void main(String[] args) throws IOException {
        String base = args.length > 0 ? args[0] : "../Testcases";
        File inDir = new File(base, "Input");
        File outDir = new File(base, "Output");
        if (!inDir.exists() && !inDir.mkdirs()) {
            throw new IOException("Cannot create " + inDir);
        }
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new IOException("Cannot create " + outDir);
        }

        Random rng = new Random(1660_000_003L);

        // 00..19: Sample and edge/base cases
        writeCase(inDir, outDir, 0, new String[]{"aabbdabdccc", "zyx", "aaababbb", "aabbcc", "oaoaaaoo", "bmefbmuyw"});
        writeCase(inDir, outDir, 1, new String[]{"a"});
        writeCase(inDir, outDir, 2, new String[]{"aa"});
        writeCase(inDir, outDir, 3, new String[]{"ab"});
        writeCase(inDir, outDir, 4, new String[]{"aaa"});
        writeCase(inDir, outDir, 5, new String[]{"aaaa"});
        writeCase(inDir, outDir, 6, new String[]{"ababab", "abababa", "abba", "abccba"});
        writeCase(inDir, outDir, 7, new String[]{"abcdefghijklmnopqrstuvwxyz"});
        writeCase(inDir, outDir, 8, new String[]{"abcdefghijklmnopqrstuvwxyza"});
        writeCase(inDir, outDir, 9, new String[]{"aabbccddeeffgghhiijjkkllmmnnooppqqrrssttuuvvwwxxyyzz"});
        writeCase(inDir, outDir, 10, new String[]{"abcabc", "abcdabcd", "abcdeedcba", "abacaba"});
        writeCase(inDir, outDir, 11, new String[]{"zzzzzzzzzz", "zzzzzzzzzzz"});
        writeCase(inDir, outDir, 12, new String[]{"aaabbbccc", "aabbc", "abbac", "acca"});
        writeCase(inDir, outDir, 13, new String[]{"a", "b", "c", "d", "e", "f", "g", "h", "i", "j"});
        writeCase(inDir, outDir, 14, new String[]{"aa", "bb", "cc", "dd", "ab", "bc", "cd", "da"});
        writeCase(inDir, outDir, 15, new String[]{"abcbac", "abacab", "bacaba", "cabacb"});
        writeCase(inDir, outDir, 16, new String[]{"xaybzcx", "xaybzcy", "xaybzcz"});
        writeCase(inDir, outDir, 17, new String[]{repeatStr("a", 100), repeatStr("a", 101)});
        writeCase(inDir, outDir, 18, new String[]{repeatStr("ab", 50), repeatStr("abc", 40)});
        writeCase(inDir, outDir, 19, new String[]{repeatStr("abccba", 20)});

        // 20..69: Mid-range random stress tests
        for (int tc = 20; tc < 70; tc++) {
            int mode = tc % 5;
            if (mode == 0) {
                int t = 1 + rng.nextInt(50);
                String[] arr = new String[t];
                int alpha = 2 + rng.nextInt(25);
                for (int i = 0; i < t; i++) {
                    arr[i] = randomStr(rng, 5 + rng.nextInt(200), alpha);
                }
                writeCase(inDir, outDir, tc, arr);
            } else if (mode == 1) {
                int t = 100 + rng.nextInt(500);
                String[] arr = new String[t];
                for (int i = 0; i < t; i++) {
                    arr[i] = randomStr(rng, 1 + rng.nextInt(30), 2 + rng.nextInt(8));
                }
                writeCase(inDir, outDir, tc, arr);
            } else if (mode == 2) {
                int n = 1000 + rng.nextInt(15_000);
                writeCase(inDir, outDir, tc, new String[]{randomStr(rng, n, 26)});
            } else if (mode == 3) {
                // Already even with random noise inserted
                int pairs = 500 + rng.nextInt(5000);
                StringBuilder sb = new StringBuilder(pairs * 3);
                for (int i = 0; i < pairs; i++) {
                    char c = (char) ('a' + rng.nextInt(26));
                    sb.append(c);
                    if (rng.nextInt(3) == 0) {
                        sb.append((char) ('a' + rng.nextInt(26)));
                    }
                    sb.append(c);
                }
                writeCase(inDir, outDir, tc, new String[]{sb.toString()});
            } else {
                // Nested blocks of random lengths
                int t = 5 + rng.nextInt(20);
                String[] arr = new String[t];
                for (int i = 0; i < t; i++) {
                    int len = 10 + rng.nextInt(300);
                    arr[i] = repeatStr(randomStr(rng, 3 + rng.nextInt(10), 26), len);
                }
                writeCase(inDir, outDir, tc, arr);
            }
        }

        // 70..99: Maximum constraint & pathological stress cases
        for (int tc = 70; tc < 100; tc++) {
            if (tc < 75) {
                // Single max string random full alphabet
                writeCase(inDir, outDir, tc, new String[]{randomStr(rng, MAX_SUM, 26)});
            } else if (tc < 80) {
                // Single max string small alphabet (triggers maximum resets)
                writeCase(inDir, outDir, tc, new String[]{randomStr(rng, MAX_SUM, 2 + (tc - 75))});
            } else if (tc == 80) {
                // All 'a' even
                writeCase(inDir, outDir, tc, new String[]{repeatStr("a", MAX_SUM)});
            } else if (tc == 81) {
                // All 'a' odd
                writeCase(inDir, outDir, tc, new String[]{repeatStr("a", MAX_SUM - 1)});
            } else if (tc == 82) {
                // Alternating "ab"
                writeCase(inDir, outDir, tc, new String[]{repeatStr("ab", MAX_SUM)});
            } else if (tc == 83) {
                // Full 26-letter cycle repeated (worst gap between pairs)
                writeCase(inDir, outDir, tc, new String[]{repeatStr("abcdefghijklmnopqrstuvwxyz", MAX_SUM)});
            } else if (tc == 84) {
                // 25 unique chars + 25th repeated
                writeCase(inDir, outDir, tc, new String[]{repeatStr("abcdefghijklmnopqrstuvwxyy", MAX_SUM)});
            } else if (tc == 85) {
                // Exact even string of 100000 pairs
                StringBuilder sb = new StringBuilder(MAX_SUM);
                for (int i = 0; i < MAX_SUM / 2; i++) {
                    char c = (char) ('a' + rng.nextInt(26));
                    sb.append(c).append(c);
                }
                writeCase(inDir, outDir, tc, new String[]{sb.toString()});
            } else if (tc < 90) {
                // t = 10000 small strings of len 20 (sum = 200000)
                String[] arr = new String[MAX_T];
                for (int i = 0; i < MAX_T; i++) {
                    arr[i] = randomStr(rng, 20, 2 + (tc - 86) * 6);
                }
                writeCase(inDir, outDir, tc, arr);
            } else if (tc < 95) {
                // t = 10000 single-char strings
                String[] arr = new String[MAX_T];
                for (int i = 0; i < MAX_T; i++) {
                    arr[i] = String.valueOf((char) ('a' + rng.nextInt(26)));
                }
                writeCase(inDir, outDir, tc, arr);
            } else if (tc == 95) {
                // Nested palindrome-like pattern
                writeCase(inDir, outDir, tc, new String[]{repeatStr("abcdefghijklmnopqrstuvwxyzyxwvutsrqponmlkjihgfedcba", MAX_SUM)});
            } else if (tc == 96) {
                // First half all distinct cycles, second half all 'a'
                writeCase(inDir, outDir, tc, new String[]{repeatStr("abcdefghijklmnopqrstuvwxyz", MAX_SUM / 2) + repeatStr("a", MAX_SUM / 2)});
            } else if (tc == 97) {
                // Heavy 'a' with rare 'b'
                char[] arr = new char[MAX_SUM];
                for (int i = 0; i < MAX_SUM; i++) {
                    arr[i] = (i % 1000 == 500) ? 'b' : 'a';
                }
                writeCase(inDir, outDir, tc, new String[]{new String(arr)});
            } else if (tc == 98) {
                // Mixed huge and tiny test cases summing to MAX_SUM
                String[] arr = new String[1001];
                arr[0] = randomStr(rng, 190_000, 26);
                for (int i = 1; i <= 1000; i++) {
                    arr[i] = randomStr(rng, 10, 26);
                }
                writeCase(inDir, outDir, tc, arr);
            } else {
                // 200 cases of length 1000
                String[] arr = new String[200];
                for (int i = 0; i < 200; i++) {
                    arr[i] = randomStr(rng, 1000, 2 + (i % 25));
                }
                writeCase(inDir, outDir, tc, arr);
            }
        }
    }
}
