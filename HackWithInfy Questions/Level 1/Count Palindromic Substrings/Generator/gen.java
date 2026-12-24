import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class gen {
    private static final int TOTAL_TESTS = 100;
    private static final int MAX_LEN = 5000;

    public static void main(String[] args) throws IOException {
        File baseDir = resolveTestcasesDir();
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        if (!inputDir.exists() && !inputDir.mkdirs()) {
            throw new IOException("Failed to create input directory: " + inputDir);
        }
        if (!outputDir.exists() && !outputDir.mkdirs()) {
            throw new IOException("Failed to create output directory: " + outputDir);
        }

        Random rng = new Random(20261005L);

        for (int tc = 0; tc < TOTAL_TESTS; tc++) {
            String s = buildTestCase(tc, rng);
            long ans = solveManacher(s);
            long check = solveExpandCenter(s);
            if (ans != check) {
                throw new AssertionError("Mismatch on tc " + tc + ": manacher=" + ans + ", expand=" + check);
            }

            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            try (PrintWriter inOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile)))) {
                inOut.println(s);
            }
            try (PrintWriter outOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile)))) {
                outOut.println(ans);
            }
        }
        System.out.println("Generated " + TOTAL_TESTS + " testcases for Count Palindromic Substrings.");
    }

    private static File resolveTestcasesDir() {
        File cwd = new File(".").getAbsoluteFile();
        if ("Generator".equals(cwd.getName()) || new File("gen.java").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static long solveManacher(String s) {
        int n = s.length();
        int m = 2 * n + 1;
        char[] t = new char[m];
        for (int i = 0; i < n; i++) {
            t[2 * i] = '#';
            t[2 * i + 1] = s.charAt(i);
        }
        t[2 * n] = '#';

        int[] p = new int[m];
        int center = 0;
        int right = 0;
        long ans = 0L;

        for (int i = 0; i < m; i++) {
            if (i < right) {
                p[i] = Math.min(right - i, p[2 * center - i]);
            }
            int l = i - p[i] - 1;
            int r = i + p[i] + 1;
            while (l >= 0 && r < m && t[l] == t[r]) {
                p[i]++;
                l--;
                r++;
            }
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
            ans += (p[i] + 1) / 2;
        }
        return ans;
    }

    private static long solveExpandCenter(String s) {
        int n = s.length();
        long count = 0L;
        for (int c = 0; c < n; c++) {
            int l = c;
            int r = c;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                count++;
                l--;
                r++;
            }
            l = c;
            r = c + 1;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                count++;
                l--;
                r++;
            }
        }
        return count;
    }

    private static String buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return "aaa";
        if (tc == 1) return "abc";
        if (tc == 2) return "abacaba";

        // 03..19: Edge / Base cases
        switch (tc) {
            case 3: return "a";
            case 4: return "z";
            case 5: return "aa";
            case 6: return "ab";
            case 7: return "aba";
            case 8: return "abba";
            case 9: return "aaaa";
            case 10: return "abccba";
            case 11: return "racecar";
            case 12: return "aaaaaa";
            case 13: return "abababab";
            case 14: return "aabbccdd";
            case 15: return "abacabadabacaba";
            case 16: return "mississippi";
            case 17: return "abcdefghijklmnopqrstuvwxyz";
            case 18: return "abcbaabcba";
            case 19: return "aabaaabaa";
            default: break;
        }

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int len;
            if (tc < 35) {
                len = 10 + rng.nextInt(90);
            } else if (tc < 55) {
                len = 100 + rng.nextInt(900);
            } else {
                len = 1000 + rng.nextInt(3000);
            }
            if (tc % 6 == 0) {
                return randomString(len, 2, rng);
            }
            if (tc % 6 == 1) {
                return randomString(len, 3, rng);
            }
            if (tc % 6 == 2) {
                return buildPalindrome(len, 4, rng);
            }
            if (tc % 6 == 3) {
                return buildAbacabaLike(len);
            }
            if (tc % 6 == 4) {
                return randomString(len, 26, rng);
            }
            return randomString(len, 5, rng);
        }

        // 70..99: Pathological & max-constraint boundary cases (|S| = 5000)
        if (tc == 70) {
            // All identical characters -> maximum possible answer 12,502,500
            return repeatChar('a', MAX_LEN);
        }
        if (tc == 71) {
            // All 'z'
            return repeatChar('z', MAX_LEN);
        }
        if (tc == 72) {
            // Two blocks of 2500 identical characters
            return repeatChar('a', MAX_LEN / 2) + repeatChar('b', MAX_LEN / 2);
        }
        if (tc == 73) {
            // Cyclic a..z -> minimum possible answer 5000
            StringBuilder sb = new StringBuilder(MAX_LEN);
            for (int i = 0; i < MAX_LEN; i++) {
                sb.append((char) ('a' + (i % 26)));
            }
            return sb.toString();
        }
        if (tc == 74) {
            // Single massive even palindrome of length 5000
            return buildPalindrome(MAX_LEN, 26, rng);
        }
        if (tc == 75) {
            // Single massive odd palindrome of length 4999
            return buildPalindrome(MAX_LEN - 1, 26, rng);
        }
        if (tc == 76) {
            // Alternating 'ab' of length 5000
            StringBuilder sb = new StringBuilder(MAX_LEN);
            for (int i = 0; i < MAX_LEN; i++) {
                sb.append((i & 1) == 0 ? 'a' : 'b');
            }
            return sb.toString();
        }
        if (tc == 77) {
            // Abacaba-like fractal structure (rich nested palindromes)
            return buildAbacabaLike(MAX_LEN);
        }
        if (tc == 78) {
            // Almost all 'a' with a few 'b' breakers
            char[] arr = new char[MAX_LEN];
            for (int i = 0; i < MAX_LEN; i++) arr[i] = 'a';
            arr[0] = 'b';
            arr[1234] = 'b';
            arr[2500] = 'c';
            arr[3777] = 'b';
            arr[MAX_LEN - 1] = 'b';
            return new String(arr);
        }
        if (tc == 79) {
            // Concatenated palindromes of varying lengths
            StringBuilder sb = new StringBuilder(MAX_LEN);
            while (sb.length() < MAX_LEN) {
                int chunk = Math.min(MAX_LEN - sb.length(), 10 + rng.nextInt(200));
                sb.append(buildPalindrome(chunk, 3, rng));
            }
            return sb.toString();
        }
        if (tc < 90) {
            // Binary alphabet stress tests at max length
            return randomString(MAX_LEN, 2, rng);
        }
        // 90..99: Full 5000-char random stress tests with varied alphabet sizes
        int alpha = (tc % 3 == 0) ? 3 : ((tc % 3 == 1) ? 6 : 26);
        return randomString(MAX_LEN, alpha, rng);
    }

    private static String repeatChar(char ch, int len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(ch);
        }
        return sb.toString();
    }

    private static String randomString(int len, int alpha, Random rng) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append((char) ('a' + rng.nextInt(alpha)));
        }
        return sb.toString();
    }

    private static String buildPalindrome(int len, int alpha, Random rng) {
        char[] arr = new char[len];
        for (int i = 0; i <= (len - 1) / 2; i++) {
            char ch = (char) ('a' + rng.nextInt(alpha));
            arr[i] = ch;
            arr[len - 1 - i] = ch;
        }
        return new String(arr);
    }

    private static String buildAbacabaLike(int len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 1; i <= len; i++) {
            int tz = Integer.numberOfTrailingZeros(i);
            sb.append((char) ('a' + (tz % 26)));
        }
        return sb.toString();
    }
}
