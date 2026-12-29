import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class gen {
    private static final int MAX_N = 100_000;

    private static String solve(String s) {
        int n = s.length();
        char[] sufMin = new char[n + 1];
        sufMin[n] = (char) ('z' + 1);
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            sufMin[i] = ch < sufMin[i + 1] ? ch : sufMin[i + 1];
        }

        char[] stack = new char[n];
        int top = 0;
        StringBuilder res = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            stack[top++] = s.charAt(i);
            char nextMin = sufMin[i + 1];
            while (top > 0 && stack[top - 1] <= nextMin) {
                res.append(stack[--top]);
            }
        }
        return res.toString() + "\n";
    }

    private static String randomString(int len, int alphaSize, char base, Random rng) {
        char[] c = new char[len];
        for (int i = 0; i < len; i++) {
            c[i] = (char) (base + rng.nextInt(alphaSize));
        }
        return new String(c);
    }

    private static String buildTest(int idx, Random rng) {
        if (idx == 0) {
            return "cab";
        }
        if (idx == 1) {
            return "acdb";
        }
        if (idx == 2) {
            return "a";
        }
        if (idx == 3) {
            return "z";
        }
        if (idx == 4) {
            return "ab";
        }
        if (idx == 5) {
            return "ba";
        }
        if (idx == 6) {
            return "aaaaa";
        }
        if (idx == 7) {
            return "zzzzz";
        }
        if (idx == 8) {
            return "abcde";
        }
        if (idx == 9) {
            return "edcba";
        }
        if (idx == 10) {
            return "bdac";
        }
        if (idx == 11) {
            return "bdda";
        }
        if (idx == 12) {
            return "bacbac";
        }
        if (idx == 13) {
            return "cbaabc";
        }
        if (idx >= 14 && idx <= 19) {
            return randomString(3 + rng.nextInt(15), 2 + rng.nextInt(6), 'a', rng);
        }
        if (idx >= 20 && idx <= 69) {
            int len = 100 + rng.nextInt(idx < 45 ? 2000 : 25000);
            int mode = idx % 5;
            if (mode == 0) {
                return randomString(len, 26, 'a', rng);
            }
            if (mode == 1) {
                return randomString(len, 2 + rng.nextInt(4), 'a', rng);
            }
            if (mode == 2) {
                int alpha = 2 + rng.nextInt(4);
                return randomString(len, alpha, (char) ('z' - alpha + 1), rng);
            }
            if (mode == 3) {
                char[] c = new char[len];
                for (int i = 0; i < len; i++) {
                    c[i] = (char) ('z' - (i % 26));
                }
                return new String(c);
            }
            char[] c = new char[len];
            for (int i = 0; i < len; i++) {
                int r = i % 52;
                c[i] = r < 26 ? (char) ('a' + r) : (char) ('z' - (r - 26));
            }
            return new String(c);
        }
        // 70..99: Worst-case & max constraints
        if (idx == 70) {
            char[] c = new char[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                c[i] = 'a';
            }
            return new String(c);
        }
        if (idx == 71) {
            char[] c = new char[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                c[i] = 'z';
            }
            return new String(c);
        }
        if (idx == 72) {
            char[] c = new char[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                c[i] = (i & 1) == 0 ? 'z' : 'a';
            }
            return new String(c);
        }
        if (idx == 73) {
            char[] c = new char[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                c[i] = (i & 1) == 0 ? 'a' : 'z';
            }
            return new String(c);
        }
        if (idx == 74) {
            char[] c = new char[MAX_N];
            for (int i = 0; i < MAX_N - 1; i++) {
                c[i] = 'z';
            }
            c[MAX_N - 1] = 'a';
            return new String(c);
        }
        if (idx == 75) {
            char[] c = new char[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                c[i] = (char) ('z' - (i % 26));
            }
            return new String(c);
        }
        if (idx == 76) {
            char[] c = new char[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                c[i] = (char) ('a' + (i % 26));
            }
            return new String(c);
        }
        if (idx == 77) {
            // Descending halves followed by 'a'
            char[] c = new char[MAX_N];
            int half = MAX_N / 2;
            for (int i = 0; i < half; i++) {
                c[i] = (char) ('b' + (i % 25));
            }
            c[half] = 'a';
            for (int i = half + 1; i < MAX_N; i++) {
                c[i] = (char) ('z' - (i % 25));
            }
            return new String(c);
        }
        if (idx % 4 == 0) {
            return randomString(MAX_N, 26, 'a', rng);
        }
        if (idx % 4 == 1) {
            return randomString(MAX_N, 2, 'a', rng);
        }
        if (idx % 4 == 2) {
            // Slowly decreasing alphabet
            char[] c = new char[MAX_N];
            int chunk = MAX_N / 26;
            for (int i = 0; i < MAX_N; i++) {
                int step = Math.min(25, i / chunk);
                c[i] = (char) ('z' - step);
            }
            return new String(c);
        }
        // Sawtooth with random noise
        char[] c = new char[MAX_N];
        for (int i = 0; i < MAX_N; i++) {
            int base = (i % 1000 < 500) ? ('a' + (i % 26)) : ('z' - (i % 26));
            c[i] = rng.nextInt(5) == 0 ? (char) ('a' + rng.nextInt(26)) : (char) base;
        }
        return new String(c);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = args.length > 0 ? args[0] : "../Testcases";
        File inDir = new File(baseDir, "Input");
        File outDir = new File(baseDir, "Output");
        if (!inDir.exists() && !inDir.mkdirs()) {
            throw new IOException("Cannot create " + inDir.getAbsolutePath());
        }
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new IOException("Cannot create " + outDir.getAbsolutePath());
        }

        Random rng = new Random(7970003L);
        for (int idx = 0; idx < 100; idx++) {
            String s = buildTest(idx, rng);
            String output = solve(s);
            String name = String.format("%02d.txt", idx);

            try (BufferedWriter iw = new BufferedWriter(new FileWriter(new File(inDir, "input" + name)))) {
                iw.write(s);
                iw.write('\n');
            }
            try (BufferedWriter ow = new BufferedWriter(new FileWriter(new File(outDir, "output" + name)))) {
                ow.write(output);
            }
        }
        System.out.println("Generated 100 testcases for Minimal string in " + baseDir);
    }
}
