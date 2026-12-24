import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class gen {
    private static final int MAX_LEN = 1_000_000;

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

        Random rng = new Random(20260415L);

        for (int tc = 0; tc < 100; tc++) {
            String s = buildTestCase(tc, rng);
            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            writeStringFile(inFile, s);
            String ans = solve(s);
            writeStringFile(outFile, ans);
        }
        System.out.println("Generated 100 test cases for Adjacent Duplicate Removal.");
    }

    private static File resolveTestcasesDir() {
        if (new File("Generator").isDirectory()) {
            return new File("Testcases");
        }
        if (new File("gen.java").isFile() || new File("../Testcases").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static void writeStringFile(File file, String s) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(file), 1 << 16))) {
            pw.println(s);
        }
    }

    private static String solve(String s) {
        int n = s.length();
        char[] stack = new char[n];
        int top = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (top > 0 && stack[top - 1] == ch) {
                top--;
            } else {
                stack[top++] = ch;
            }
        }
        return (top == 0) ? "EMPTY" : new String(stack, 0, top);
    }

    private static String buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return "abbaca";
        if (tc == 1) return "aabb";
        if (tc == 2) return "abcd";

        // 03..19: Edge and base cases
        if (tc == 3) return "a";
        if (tc == 4) return "aa";
        if (tc == 5) return "ab";
        if (tc == 6) return "aaa";
        if (tc == 7) return "aaaa";
        if (tc == 8) return "abccba";
        if (tc == 9) return "abcba";
        if (tc == 10) return "abccbaabccba";
        if (tc == 11) return "ababababab";
        if (tc == 12) return "aaabbbccc";
        if (tc == 13) return "azxxzy";
        if (tc == 14) return "aabccba";
        if (tc == 15) return "abcdefghijklmnopqrstuvwxyzzyxwvutsrqponmlkjihgfedcba";
        if (tc == 16) return "abba";
        if (tc == 17) return "abbc";
        if (tc == 18) return "aaaabbbbccccdddd";
        if (tc == 19) return "abccbad";

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int n = 20 + rng.nextInt(40_000);
            int mode = tc % 5;
            if (mode == 0) {
                return randomString(n, 2, rng);
            } else if (mode == 1) {
                return randomString(n, 4, rng);
            } else if (mode == 2) {
                return randomString(n, 26, rng);
            } else if (mode == 3) {
                // Even-length nested palindrome (collapses to EMPTY)
                int half = (n / 2);
                return buildPalindrome(half, true, rng);
            } else {
                // Random insertions of cancellable pairs into base string
                return buildRandomReducible(n, rng);
            }
        }

        // 70..99: Pathological and max-constraint stress cases
        int n = (tc >= 80) ? MAX_LEN : (500_000 + rng.nextInt(500_001));
        int type = tc % 6;
        if (type == 0) {
            // Even-length nested palindrome of size up to 10^6 (worst-case push then pop)
            int half = n / 2;
            return buildPalindrome(half, true, rng);
        } else if (type == 1) {
            // All identical characters ('z')
            char[] c = new char[n];
            for (int i = 0; i < n; i++) c[i] = 'z';
            if (tc % 2 == 1 && n == MAX_LEN) {
                // Make 999,999 'z's to test odd-length near-max
                return new String(c, 0, MAX_LEN - 1);
            }
            return new String(c);
        } else if (type == 2) {
            // Alternating 'a' and 'b' (no cancellations -> 10^6 output)
            char[] c = new char[n];
            for (int i = 0; i < n; i++) c[i] = (i % 2 == 0) ? 'a' : 'b';
            return new String(c);
        } else if (type == 3) {
            // Small alphabet random (heavy local cascades)
            return randomString(n, 3, rng);
        } else if (type == 4) {
            // Full alphabet random
            return randomString(n, 26, rng);
        } else {
            // Multi-block nested collapsible segments with a small surviving core
            return buildRandomReducible(n, rng);
        }
    }

    private static String randomString(int n, int alphabet, Random rng) {
        char[] c = new char[n];
        for (int i = 0; i < n; i++) {
            c[i] = (char) ('a' + rng.nextInt(alphabet));
        }
        return new String(c);
    }

    private static String buildPalindrome(int half, boolean even, Random rng) {
        int len = even ? (half * 2) : (half * 2 + 1);
        char[] c = new char[len];
        for (int i = 0; i < half; i++) {
            char ch = (char) ('a' + rng.nextInt(26));
            c[i] = ch;
            c[len - 1 - i] = ch;
        }
        if (!even) {
            c[half] = (char) ('a' + rng.nextInt(26));
        }
        return new String(c);
    }

    private static String buildRandomReducible(int targetLen, Random rng) {
        char[] c = new char[targetLen];
        int pos = 0;
        // Build hierarchical matched pairs with occasional uncancelled anchor chars
        int[] openStack = new int[targetLen];
        int top = 0;
        while (pos < targetLen) {
            int rem = targetLen - pos;
            if (top > 0 && (top >= rem || rng.nextInt(3) == 0)) {
                c[pos++] = (char) openStack[--top];
            } else if (rem >= 2 && rng.nextInt(10) != 0) {
                char ch = (char) ('a' + rng.nextInt(26));
                c[pos++] = ch;
                openStack[top++] = ch;
            } else {
                c[pos++] = (char) ('a' + rng.nextInt(26));
            }
        }
        return new String(c);
    }
}
