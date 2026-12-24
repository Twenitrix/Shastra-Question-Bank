import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class gen {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String ALL_LETTERS = UPPER + LOWER;

    public static String solve(String s, String t) {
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

    private static String randomString(Random rand, int len, String alphabet) {
        StringBuilder sb = new StringBuilder(len);
        int alphaLen = alphabet.length();
        for (int i = 0; i < len; i++) {
            sb.append(alphabet.charAt(rand.nextInt(alphaLen)));
        }
        return sb.toString();
    }

    private static String repeatChar(char c, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    private static String shuffleString(Random rand, String input) {
        char[] arr = input.toCharArray();
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return new String(arr);
    }

    private static void validateTestCase(int idx, String s, String t) {
        if (s == null || t == null) {
            throw new IllegalStateException("Null string at test " + idx);
        }
        if (s.length() < 1 || s.length() > 1_000_000 || t.length() < 1 || t.length() > 1_000_000) {
            throw new IllegalStateException("Length out of bounds at test " + idx + ": |S|=" + s.length() + ", |T|=" + t.length());
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                throw new IllegalStateException("Non-letter in S at test " + idx + ": " + c);
            }
        }
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                throw new IllegalStateException("Non-letter in T at test " + idx + ": " + c);
            }
        }
    }

    static class TestCase {
        String s;
        String t;

        TestCase(String s, String t) {
            this.s = s;
            this.t = t;
        }
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Shortest Evidence Window/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        List<TestCase> cases = new ArrayList<>(100);
        Random rand = new Random(20261218L);

        // 00 - 02: Official Sample Test Cases from Snapshot
        cases.add(new TestCase("ADOBECODEBANC", "ABC"));
        cases.add(new TestCase("a", "aa"));
        cases.add(new TestCase("aaflslflsldkalskaaa", "aaa"));

        // 03 - 15: Small Edge & Corner Cases
        cases.add(new TestCase("z", "z"));
        cases.add(new TestCase("a", "b"));
        cases.add(new TestCase("a", "A")); // case sensitivity
        cases.add(new TestCase("AaBbCc", "aB"));
        cases.add(new TestCase("xAByBAz", "AB")); // tie-breaking earliest start
        cases.add(new TestCase("abCdeFbaCdeF", "abC")); // tie-breaking identical lengths
        cases.add(new TestCase("abcde", "ecdba")); // exact permutation of full S
        cases.add(new TestCase("abc", "abca")); // |S| < |T|
        cases.add(new TestCase("XYZabcdef", "ZYX")); // window at start
        cases.add(new TestCase("abcdefXYZ", "ZYX")); // window at end
        cases.add(new TestCase("aabbc", "abc")); // duplicate handling
        cases.add(new TestCase("aabbaa", "aaaaa")); // duplicate shortage -> -1
        cases.add(new TestCase("cabwefgewcwaefgcf", "cae")); // tricky shrinking case

        // 16 - 39: Small-to-Medium Cases (|S| from 20 to 5,000)
        int[] medLens = {
            20, 35, 50, 75, 100, 150, 200, 300,
            400, 500, 650, 800, 1000, 1200, 1500, 1800,
            2000, 2500, 3000, 3500, 4000, 4500, 4800, 5000
        };
        for (int i = 0; i < medLens.length; i++) {
            int sLen = medLens[i];
            String alpha = (i % 3 == 0) ? UPPER : ((i % 3 == 1) ? LOWER : ALL_LETTERS);
            String s = randomString(rand, sLen, alpha);
            int tLen = Math.max(1, Math.min(sLen, 2 + rand.nextInt(Math.max(2, sLen / 5))));
            if (i % 5 == 0) {
                // Plant a valid window from a random substring of S shuffled
                int start = rand.nextInt(Math.max(1, sLen - tLen + 1));
                String t = shuffleString(rand, s.substring(start, start + tLen));
                cases.add(new TestCase(s, t));
            } else if (i % 5 == 1) {
                // Impossible case by picking a small alphabet and demanding extra char not in S
                String subAlpha = alpha.substring(0, Math.min(10, alpha.length()));
                char missing = alpha.charAt(alpha.length() - 1);
                String sSub = randomString(rand, sLen, subAlpha);
                String t = randomString(rand, Math.min(tLen, 50), subAlpha) + missing;
                cases.add(new TestCase(sSub, t));
            } else if (i % 5 == 2) {
                // Repeated characters with small alphabet
                String smallAlpha = (i % 2 == 0) ? "abc" : "ABab";
                String sRep = randomString(rand, sLen, smallAlpha);
                String tRep = randomString(rand, Math.max(2, tLen / 2), smallAlpha);
                cases.add(new TestCase(sRep, tRep));
            } else if (i % 5 == 3) {
                // Case-sensitivity trap: S is lowercase only, T includes one uppercase
                String sLow = randomString(rand, sLen, LOWER);
                String tMix = randomString(rand, Math.min(30, tLen), LOWER) + "Z";
                cases.add(new TestCase(sLow, tMix));
            } else {
                // Full alphabet coverage
                String t = randomString(rand, Math.min(52, sLen), ALL_LETTERS);
                cases.add(new TestCase(s, t));
            }
        }

        // 40 - 69: Medium-to-Large Cases (|S| from 10,000 to 200,000)
        int[] largeLens = {
            10000, 12000, 15000, 18000, 20000, 25000, 30000, 35000, 40000, 45000,
            50000, 60000, 70000, 80000, 90000, 100000, 110000, 120000, 130000, 140000,
            150000, 160000, 170000, 180000, 185000, 190000, 195000, 198000, 199000, 200000
        };
        for (int i = 0; i < largeLens.length; i++) {
            int sLen = largeLens[i];
            int mode = i % 6;
            if (mode == 0) {
                // Multiple minimal planted windows to test tie-breaking
                String noise = randomString(rand, sLen - 500, "abcdef");
                String needle = "XYZ";
                int pos1 = sLen / 4;
                int pos2 = (3 * sLen) / 4;
                StringBuilder sb = new StringBuilder(sLen);
                sb.append(noise, 0, pos1).append(needle)
                  .append(noise, pos1, pos2).append("ZYX")
                  .append(noise, pos2, noise.length());
                cases.add(new TestCase(sb.toString(), "XYZ"));
            } else if (mode == 1) {
                // Huge T = substring shuffled
                String s = randomString(rand, sLen, ALL_LETTERS);
                int tLen = sLen / 2;
                int start = rand.nextInt(sLen - tLen + 1);
                String t = shuffleString(rand, s.substring(start, start + tLen));
                cases.add(new TestCase(s, t));
            } else if (mode == 2) {
                // Missing 1 character count -> -1
                String s = repeatChar('a', sLen / 2) + repeatChar('b', sLen - sLen / 2);
                String t = repeatChar('a', sLen / 2 + 1) + "b";
                cases.add(new TestCase(s, t));
            } else if (mode == 3) {
                // Single minimal window right at the very end
                StringBuilder sb = new StringBuilder(sLen);
                sb.append(randomString(rand, sLen - 100, "abcdefghijklmnopqrst"));
                String tail = ALL_LETTERS + UPPER;
                sb.append(tail.substring(0, Math.min(100, tail.length())));
                while (sb.length() < sLen) sb.append('a');
                String t = "UVWXYZ";
                cases.add(new TestCase(sb.toString(), t));
            } else if (mode == 4) {
                // Small alphabet high repetition
                String s = randomString(rand, sLen, "abcdABCD");
                String t = randomString(rand, Math.min(5000, sLen / 10), "abcdABCD");
                cases.add(new TestCase(s, t));
            } else {
                // Full 52-letter string
                String s = randomString(rand, sLen, ALL_LETTERS);
                String t = ALL_LETTERS + ALL_LETTERS;
                cases.add(new TestCase(s, t));
            }
        }

        // 70 - 89: Very Large Cases (|S| from 250,000 to 800,000)
        int[] vLargeLens = {
            250000, 280000, 300000, 320000, 350000, 380000, 400000, 430000, 460000, 500000,
            520000, 550000, 580000, 600000, 640000, 680000, 700000, 740000, 770000, 800000
        };
        for (int i = 0; i < vLargeLens.length; i++) {
            int sLen = vLargeLens[i];
            int mode = i % 5;
            if (mode == 0) {
                String s = randomString(rand, sLen, ALL_LETTERS);
                String t = shuffleString(rand, s.substring(sLen / 3, sLen / 3 + 5000));
                cases.add(new TestCase(s, t));
            } else if (mode == 1) {
                String s = randomString(rand, sLen, UPPER);
                String t = randomString(rand, 100000, UPPER);
                cases.add(new TestCase(s, t));
            } else if (mode == 2) {
                // Almost impossible: T requires one char absent from S
                String s = randomString(rand, sLen, LOWER);
                String t = randomString(rand, 50000, LOWER) + "Q";
                cases.add(new TestCase(s, t));
            } else if (mode == 3) {
                // Window spans almost entire S
                StringBuilder sb = new StringBuilder(sLen);
                sb.append('Q');
                sb.append(randomString(rand, sLen - 2, "abcdef"));
                sb.append('R');
                cases.add(new TestCase(sb.toString(), "QR"));
            } else {
                String s = randomString(rand, sLen, "xyzXYZ");
                String t = repeatChar('x', 50000) + repeatChar('Z', 50000);
                cases.add(new TestCase(s, t));
            }
        }

        // 90 - 99: Max Constraint Stress Cases (|S|, |T| up to 1,000,000)
        // 90: |S| = 1,000,000, |T| = 1,000,000 exact match / shuffled
        {
            String s = randomString(rand, 1_000_000, ALL_LETTERS);
            String t = shuffleString(rand, s);
            cases.add(new TestCase(s, t));
        }
        // 91: |S| = 1,000,000, |T| = 1,000,000 off by 1 character -> -1
        {
            String s = repeatChar('a', 999_999) + "b";
            String t = repeatChar('a', 1_000_000);
            cases.add(new TestCase(s, t));
        }
        // 92: |S| = 1,000,000, |T| = 1 at very end
        {
            String s = repeatChar('a', 999_999) + "Z";
            cases.add(new TestCase(s, "Z"));
        }
        // 93: |S| = 1,000,000, full span required ("bc")
        {
            String s = "b" + repeatChar('a', 999_998) + "c";
            cases.add(new TestCase(s, "cb"));
        }
        // 94: |S| = 1,000,000, |T| = 52 (all letters), tight planted window near end
        {
            StringBuilder sb = new StringBuilder(1_000_000);
            sb.append(randomString(rand, 900_000, "abcde"));
            sb.append(ALL_LETTERS);
            sb.append(randomString(rand, 1_000_000 - sb.length(), "fghij"));
            cases.add(new TestCase(sb.toString(), shuffleString(rand, ALL_LETTERS)));
        }
        // 95: |S| = 1,000,000, |T| = 100,000 random mixed letters
        {
            String s = randomString(rand, 1_000_000, ALL_LETTERS);
            String t = randomString(rand, 100_000, ALL_LETTERS);
            cases.add(new TestCase(s, t));
        }
        // 96: |S| = 1,000,000, |T| = 500,000 random mixed letters
        {
            String s = randomString(rand, 1_000_000, ALL_LETTERS);
            String t = randomString(rand, 500_000, ALL_LETTERS);
            cases.add(new TestCase(s, t));
        }
        // 97: |S| = 1,000,000, tie-breaking between two planted length-1000 windows
        {
            String win = randomString(rand, 1000, "MNOPQRSTUV");
            String filler = randomString(rand, 498_500, "abcdef");
            StringBuilder sb = new StringBuilder(1_000_000);
            sb.append(filler, 0, 100_000)
              .append(win)
              .append(filler, 100_000, 498_500)
              .append(shuffleString(rand, win));
            while (sb.length() < 1_000_000) {
                sb.append('x');
            }
            cases.add(new TestCase(sb.toString(), win));
        }
        // 98: |S| = 1,000,000, |T| = 50,000 ('a' x 50000), dense 'a' block near index 700,000
        {
            StringBuilder sb = new StringBuilder(1_000_000);
            for (int i = 0; i < 350_000; i++) {
                sb.append((i & 1) == 0 ? 'a' : 'b');
            }
            sb.append(repeatChar('a', 50_000));
            while (sb.length() < 1_000_000) {
                sb.append('b');
            }
            cases.add(new TestCase(sb.toString(), repeatChar('a', 50_000)));
        }
        // 99: |S| = 1,000,000, |T| = 999,999, |S| missing one char needed by |T|
        {
            String s = randomString(rand, 1_000_000, UPPER + "abcdefghijklmnopqrstuvwxy"); // no 'z'
            String t = randomString(rand, 999_998, UPPER + "abcdefghijklmnopqrstuvwxy") + "z";
            cases.add(new TestCase(s, t));
        }

        if (cases.size() != 100) {
            throw new IllegalStateException("Expected 100 test cases, got " + cases.size());
        }

        System.out.println("Total test cases prepared: " + cases.size());

        for (int i = 0; i < cases.size(); i++) {
            TestCase tc = cases.get(i);
            validateTestCase(i, tc.s, tc.t);

            String idxStr = String.format("%02d", i);
            File inFile = new File(inDir, "input" + idxStr + ".txt");
            File outFile = new File(outDir, "output" + idxStr + ".txt");

            try (PrintWriter pw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile)))) {
                pw.println(tc.s);
                pw.println(tc.t);
            }

            String ans = solve(tc.s, tc.t);
            try (PrintWriter pw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile)))) {
                pw.println(ans);
            }
        }

        System.out.println("All 100 test cases written successfully.");
    }
}
