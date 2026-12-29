import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final int MAX_S1 = 10_000;
    private static final int MAX_S2 = 1_000_000;

    private static int solve(byte[] s1, byte[] s2) {
        int n1 = s1.length;
        int[][] next = new int[n1 + 1][26];
        Arrays.fill(next[n1], -1);
        for (int i = n1 - 1; i >= 0; i--) {
            System.arraycopy(next[i + 1], 0, next[i], 0, 26);
            next[i][s1[i] - 'a'] = i;
        }

        for (int i = 0; i < s2.length; i++) {
            if (next[0][s2[i] - 'a'] == -1) {
                return -1;
            }
        }

        int copies = 1;
        int pos = 0;
        for (int i = 0; i < s2.length; i++) {
            int c = s2[i] - 'a';
            if (next[pos][c] == -1) {
                copies++;
                pos = 0;
            }
            pos = next[pos][c] + 1;
        }
        return copies;
    }

    private static byte[] randomString(Random rng, int len, int alpha) {
        byte[] s = new byte[len];
        for (int i = 0; i < len; i++) {
            s[i] = (byte) ('a' + rng.nextInt(alpha));
        }
        return s;
    }

    private static byte[] randomFromAlphabet(Random rng, int len, byte[] alphabet) {
        byte[] s = new byte[len];
        for (int i = 0; i < len; i++) {
            s[i] = alphabet[rng.nextInt(alphabet.length)];
        }
        return s;
    }

    private static byte[] uniqueChars(byte[] s) {
        boolean[] seen = new boolean[26];
        int count = 0;
        for (byte b : s) {
            int idx = b - 'a';
            if (!seen[idx]) {
                seen[idx] = true;
                count++;
            }
        }
        byte[] res = new byte[count];
        int p = 0;
        for (int i = 0; i < 26; i++) {
            if (seen[i]) {
                res[p++] = (byte) ('a' + i);
            }
        }
        return res;
    }

    private static byte[] repeatChar(char c, int len) {
        byte[] s = new byte[len];
        Arrays.fill(s, (byte) c);
        return s;
    }

    private static byte[] reverseBytes(byte[] a) {
        byte[] r = new byte[a.length];
        for (int i = 0; i < a.length; i++) {
            r[i] = a[a.length - 1 - i];
        }
        return r;
    }

    private static void writeCase(File inDir, File outDir, int idx, byte[] s1, byte[] s2) throws IOException {
        String name = String.format("%02d.txt", idx);
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + name)), 1 << 16)) {
            bos.write(s1);
            bos.write('\n');
            bos.write(s2);
            bos.write('\n');
        }
        int ans = solve(s1, s2);
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + name)))) {
            bos.write((ans + "\n").getBytes(StandardCharsets.US_ASCII));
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

        Random rng = new Random(91_000_001L);

        // 00..19: Samples, edge, and base cases
        writeCase(inDir, outDir, 0, "abc".getBytes(StandardCharsets.US_ASCII), "xyz".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 1, "abcd".getBytes(StandardCharsets.US_ASCII), "dabc".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 2, "a".getBytes(StandardCharsets.US_ASCII), "a".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 3, "a".getBytes(StandardCharsets.US_ASCII), "b".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 4, "a".getBytes(StandardCharsets.US_ASCII), "aaaaa".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 5, "z".getBytes(StandardCharsets.US_ASCII), "zzzzzzzzzz".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 6, "abcdefghijklmnopqrstuvwxyz".getBytes(StandardCharsets.US_ASCII),
                "zyxwvutsrqponmlkjihgfedcba".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 7, "abcdefghijklmnopqrstuvwxyz".getBytes(StandardCharsets.US_ASCII),
                "abcdefghijklmnopqrstuvwxyz".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 8, "abcde".getBytes(StandardCharsets.US_ASCII), "zabcde".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 9, "abcde".getBytes(StandardCharsets.US_ASCII), "abcdez".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 10, "abcde".getBytes(StandardCharsets.US_ASCII), "abczde".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 11, "ab".getBytes(StandardCharsets.US_ASCII), "ababababab".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 12, "ab".getBytes(StandardCharsets.US_ASCII), "bababababa".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 13, "aabbaa".getBytes(StandardCharsets.US_ASCII), "aaaaaa".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 14, "aabbaa".getBytes(StandardCharsets.US_ASCII), "aaaaaaa".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 15, "abcd".getBytes(StandardCharsets.US_ASCII), "ddcba".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 16, "xyz".getBytes(StandardCharsets.US_ASCII), "z".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 17, "xyz".getBytes(StandardCharsets.US_ASCII), "zzxx".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 18, "mississippi".getBytes(StandardCharsets.US_ASCII), "pissimiss".getBytes(StandardCharsets.US_ASCII));
        writeCase(inDir, outDir, 19, "a".getBytes(StandardCharsets.US_ASCII), repeatChar('a', 1000));

        // 20..69: Mid-range random stress cases with varied distributions
        for (int tc = 20; tc < 70; tc++) {
            int mode = tc % 5;
            int n1;
            int n2;
            byte[] s1;
            byte[] s2;
            if (mode == 0) {
                // Small alphabet, full matchable
                int alpha = 2 + rng.nextInt(4);
                n1 = 10 + rng.nextInt(400);
                n2 = 100 + rng.nextInt(15_000);
                s1 = randomString(rng, n1, alpha);
                s2 = randomFromAlphabet(rng, n2, uniqueChars(s1));
            } else if (mode == 1) {
                // Full alphabet, matchable
                n1 = 50 + rng.nextInt(2000);
                n2 = 500 + rng.nextInt(30_000);
                s1 = randomString(rng, n1, 26);
                s2 = randomFromAlphabet(rng, n2, uniqueChars(s1));
            } else if (mode == 2) {
                // Impossible case with missing char placed near end
                int alpha = 5 + rng.nextInt(20);
                n1 = 20 + rng.nextInt(1000);
                n2 = 500 + rng.nextInt(20_000);
                s1 = randomString(rng, n1, alpha);
                s2 = randomFromAlphabet(rng, n2, uniqueChars(s1));
                s2[n2 - 1 - rng.nextInt(Math.min(10, n2))] = (byte) ('a' + alpha);
            } else if (mode == 3) {
                // Heavy single character + rare separator
                n1 = 100 + rng.nextInt(1500);
                n2 = 1000 + rng.nextInt(40_000);
                s1 = repeatChar('a', n1);
                s1[n1 - 1] = 'b';
                s1[0] = 'c';
                s2 = new byte[n2];
                for (int i = 0; i < n2; i++) {
                    int r = rng.nextInt(20);
                    s2[i] = (byte) (r == 0 ? 'b' : (r == 1 ? 'c' : 'a'));
                }
            } else {
                // Reversed chunks
                n1 = 20 + rng.nextInt(500);
                n2 = 1000 + rng.nextInt(25_000);
                s1 = randomString(rng, n1, 26);
                byte[] rev = reverseBytes(s1);
                s2 = new byte[n2];
                for (int i = 0; i < n2; i++) {
                    s2[i] = rev[i % n1];
                }
            }
            writeCase(inDir, outDir, tc, s1, s2);
        }

        // 70..99: Pathological worst-case & max-constraint stress tests
        for (int tc = 70; tc < 100; tc++) {
            byte[] s1;
            byte[] s2;
            if (tc < 75) {
                // Large s1 = 10000, s2 = 100000..300000, random matchable
                s1 = randomString(rng, MAX_S1, 26);
                byte[] alpha = uniqueChars(s1);
                s2 = randomFromAlphabet(rng, 100_000 + rng.nextInt(200_001), alpha);
            } else if (tc < 80) {
                // Skewed alphabet (only 'a'..'z' once at end of s1)
                s1 = repeatChar('a', MAX_S1);
                for (int c = 1; c < 26; c++) {
                    s1[MAX_S1 - 26 + c] = (byte) ('a' + c);
                }
                s2 = new byte[200_000];
                for (int i = 0; i < s2.length; i++) {
                    s2[i] = (byte) ('z' - (i % 25));
                }
            } else if (tc < 85) {
                // Impossible at very last character of max-length s2
                s1 = randomString(rng, MAX_S1, 25);
                s2 = randomFromAlphabet(rng, 300_000, uniqueChars(s1));
                s2[s2.length - 1] = 'z';
            } else if (tc < 90) {
                // Max s1 = 10000, s2 = 500000, single-char rare wrap
                s1 = repeatChar('a', MAX_S1);
                s1[MAX_S1 / 2] = 'b';
                s1[MAX_S1 - 1] = 'c';
                s2 = new byte[500_000];
                for (int i = 0; i < s2.length; i++) {
                    s2[i] = (byte) (i % 2 == 0 ? 'c' : 'b');
                }
            } else if (tc == 90) {
                // True max: s1 = "a", s2 = 1e6 'a's -> ans = 1000000
                s1 = new byte[]{'a'};
                s2 = repeatChar('a', MAX_S2);
            } else if (tc == 91) {
                // True max: s1 = len 10000 ('a'..'y' + 'z'), s2 = 1e6 alternating 'z','y' -> ans = 1000000
                s1 = repeatChar('a', MAX_S1);
                s1[MAX_S1 - 2] = 'y';
                s1[MAX_S1 - 1] = 'z';
                s2 = new byte[MAX_S2];
                for (int i = 0; i < MAX_S2; i++) {
                    s2[i] = (byte) (i % 2 == 0 ? 'z' : 'y');
                }
            } else if (tc == 92) {
                // True max: s1 = len 10000 full alphabet repeated, s2 = exact reverse -> 1 copy per char
                s1 = new byte[MAX_S1];
                for (int i = 0; i < MAX_S1; i++) {
                    s1[i] = (byte) ('a' + (i % 26));
                }
                s2 = new byte[MAX_S2];
                for (int i = 0; i < MAX_S2; i++) {
                    s2[i] = (byte) ('z' - (i % 26));
                }
            } else if (tc == 93) {
                // True max: s1 = len 10000 all 'a'..'y', s2 = 1e6 ending in 'z' -> -1
                s1 = randomString(rng, MAX_S1, 25);
                s2 = randomFromAlphabet(rng, MAX_S2, uniqueChars(s1));
                s2[MAX_S2 - 1] = 'z';
            } else if (tc == 94) {
                // True max: s1 = len 10000 random, s2 = 1e6 random exact matchable
                s1 = randomString(rng, MAX_S1, 26);
                s2 = randomFromAlphabet(rng, MAX_S2, uniqueChars(s1));
            } else if (tc == 95) {
                // True max: s1 = len 10000, s2 = 100 copies of s1 -> ans = 100
                s1 = randomString(rng, MAX_S1, 26);
                s2 = new byte[MAX_S2];
                for (int i = 0; i < MAX_S2; i++) {
                    s2[i] = s1[i % MAX_S1];
                }
            } else if (tc == 96) {
                // True max: s1 = len 10000, s2 = 100 copies of s1 shifted by 1 -> ans = 101
                s1 = randomString(rng, MAX_S1, 26);
                s2 = new byte[MAX_S2];
                for (int i = 0; i < MAX_S2; i++) {
                    s2[i] = s1[(i + 1) % MAX_S1];
                }
            } else if (tc == 97) {
                // True max: s1 = len 10000 binary, s2 = 1e6 binary
                s1 = randomString(rng, MAX_S1, 2);
                s2 = randomFromAlphabet(rng, MAX_S2, uniqueChars(s1));
            } else if (tc == 98) {
                // True max: s1 = 9999 'a's + 'b', s2 = 1e6 'b's -> ans = 1000000
                s1 = repeatChar('a', MAX_S1);
                s1[MAX_S1 - 1] = 'b';
                s2 = repeatChar('b', MAX_S2);
            } else {
                // True max: s1 = len 10000 descending, s2 = 1e6 ascending
                s1 = new byte[MAX_S1];
                for (int i = 0; i < MAX_S1; i++) {
                    s1[i] = (byte) ('z' - (i % 26));
                }
                s2 = new byte[MAX_S2];
                for (int i = 0; i < MAX_S2; i++) {
                    s2[i] = (byte) ('a' + (i % 26));
                }
            }
            writeCase(inDir, outDir, tc, s1, s2);
        }
    }
}
