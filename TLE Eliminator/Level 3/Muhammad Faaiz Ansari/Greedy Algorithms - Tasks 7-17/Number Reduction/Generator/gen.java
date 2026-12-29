import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class gen {
    private static final int MAX_SUM_LEN = 500_000;

    private static final class TestCase {
        final String x;
        final int k;

        TestCase(String x, int k) {
            this.x = x;
            this.k = k;
        }
    }

    private static String solveCase(String x, int k) {
        int n = x.length();
        int bestPos = 0;
        char bestDigit = x.charAt(0);
        for (int i = 1; i <= k; i++) {
            char ch = x.charAt(i);
            if (ch != '0' && ch < bestDigit) {
                bestDigit = ch;
                bestPos = i;
            }
        }

        int remK = k - bestPos;
        char[] stack = new char[n];
        int top = 0;
        stack[top++] = bestDigit;

        for (int i = bestPos + 1; i < n; i++) {
            char ch = x.charAt(i);
            while (top > 1 && remK > 0 && stack[top - 1] > ch) {
                top--;
                remK--;
            }
            stack[top++] = ch;
        }

        return new String(stack, 0, n - k);
    }

    private static String solve(TestCase[] cases) {
        StringBuilder sb = new StringBuilder();
        for (TestCase tc : cases) {
            sb.append(solveCase(tc.x, tc.k)).append('\n');
        }
        return sb.toString();
    }

    private static String formatInput(TestCase[] cases) {
        StringBuilder sb = new StringBuilder();
        sb.append(cases.length).append('\n');
        for (TestCase tc : cases) {
            sb.append(tc.x).append('\n').append(tc.k).append('\n');
        }
        return sb.toString();
    }

    private static String randomDigits(int len, Random rng, boolean manyZeros) {
        char[] c = new char[len];
        c[0] = (char) ('1' + rng.nextInt(9));
        for (int i = 1; i < len; i++) {
            if (manyZeros && rng.nextInt(2) == 0) {
                c[i] = '0';
            } else {
                c[i] = (char) ('0' + rng.nextInt(10));
            }
        }
        return new String(c);
    }

    private static TestCase[] buildTest(int idx, Random rng) {
        if (idx == 0) {
            return new TestCase[] {
                new TestCase("10000", 4),
                new TestCase("1337", 0),
                new TestCase("987654321", 6),
                new TestCase("66837494128", 5),
                new TestCase("7808652", 3)
            };
        }
        if (idx == 1) {
            return new TestCase[] {
                new TestCase("1", 0),
                new TestCase("9", 0),
                new TestCase("10", 0),
                new TestCase("10", 1),
                new TestCase("90", 1),
                new TestCase("10002", 1),
                new TestCase("50012", 2),
                new TestCase("5012", 2),
                new TestCase("50201", 2)
            };
        }
        if (idx == 2) {
            return new TestCase[] {
                new TestCase("123456789", 0),
                new TestCase("123456789", 4),
                new TestCase("123456789", 8),
                new TestCase("987654321", 0),
                new TestCase("987654321", 4),
                new TestCase("987654321", 8),
                new TestCase("555555", 3),
                new TestCase("909090", 3)
            };
        }
        if (idx == 3) {
            return new TestCase[] {
                new TestCase("20001000", 3),
                new TestCase("20001000", 4),
                new TestCase("20001000", 5),
                new TestCase("20001000", 7),
                new TestCase("111000111", 3),
                new TestCase("111000111", 5),
                new TestCase("900080007", 4),
                new TestCase("900080007", 8)
            };
        }
        if (idx == 4) {
            return new TestCase[] {
                new TestCase("30201", 1),
                new TestCase("30201", 2),
                new TestCase("30201", 3),
                new TestCase("30201", 4),
                new TestCase("432101234", 4),
                new TestCase("432101234", 5),
                new TestCase("10203040", 3),
                new TestCase("10203040", 4)
            };
        }
        if (idx >= 5 && idx <= 19) {
            int t = 20 + rng.nextInt(30);
            TestCase[] cases = new TestCase[t];
            for (int i = 0; i < t; i++) {
                int len = 1 + rng.nextInt(15);
                int k = (i % 5 == 0) ? 0 : (i % 5 == 1 ? len - 1 : rng.nextInt(len));
                String s = randomDigits(len, rng, idx % 2 == 0);
                cases[i] = new TestCase(s, k);
            }
            return cases;
        }
        if (idx >= 20 && idx <= 69) {
            int t;
            int maxLen;
            if (idx < 35) {
                t = 100 + rng.nextInt(100);
                maxLen = 200;
            } else if (idx < 55) {
                t = 20 + rng.nextInt(30);
                maxLen = 5000;
            } else {
                t = 5 + rng.nextInt(10);
                maxLen = 50000;
            }
            TestCase[] cases = new TestCase[t];
            int rem = MAX_SUM_LEN;
            for (int i = 0; i < t; i++) {
                int left = t - i;
                int cap = Math.min(maxLen, rem - (left - 1));
                int len = 1 + rng.nextInt(Math.max(1, cap));
                rem -= len;
                int mode = (idx + i) % 5;
                String s;
                if (mode == 0) {
                    s = randomDigits(len, rng, true);
                } else if (mode == 1) {
                    s = randomDigits(len, rng, false);
                } else if (mode == 2) {
                    char[] c = new char[len];
                    for (int j = 0; j < len; j++) {
                        c[j] = (char) ('9' - (j % 9));
                    }
                    s = new String(c);
                } else if (mode == 3) {
                    char[] c = new char[len];
                    c[0] = (char) ('1' + rng.nextInt(9));
                    for (int j = 1; j < len; j++) {
                        c[j] = (j % 2 == 0) ? (char) ('1' + rng.nextInt(9)) : '0';
                    }
                    s = new String(c);
                } else {
                    char[] c = new char[len];
                    for (int j = 0; j < len; j++) {
                        c[j] = (char) ('1' + (j % 9));
                    }
                    s = new String(c);
                }
                int k = (len == 1) ? 0 : rng.nextInt(len);
                cases[i] = new TestCase(s, k);
            }
            return cases;
        }
        // 70..99: Worst-case & max constraints
        if (idx == 70) {
            char[] c = new char[MAX_SUM_LEN];
            for (int i = 0; i < MAX_SUM_LEN; i++) {
                c[i] = (i & 1) == 0 ? '9' : '0';
            }
            return new TestCase[] {new TestCase(new String(c), MAX_SUM_LEN / 2)};
        }
        if (idx == 71) {
            char[] c = new char[MAX_SUM_LEN];
            for (int i = 0; i < MAX_SUM_LEN; i++) {
                c[i] = (i & 1) == 0 ? '9' : '0';
            }
            return new TestCase[] {new TestCase(new String(c), MAX_SUM_LEN - 1)};
        }
        if (idx == 72) {
            char[] c = new char[MAX_SUM_LEN];
            for (int i = 0; i < MAX_SUM_LEN; i++) {
                c[i] = '9';
            }
            return new TestCase[] {new TestCase(new String(c), 250_000)};
        }
        if (idx == 73) {
            char[] c = new char[MAX_SUM_LEN];
            c[0] = '9';
            for (int i = 1; i < MAX_SUM_LEN; i++) {
                c[i] = '0';
            }
            c[MAX_SUM_LEN - 1] = '1';
            return new TestCase[] {new TestCase(new String(c), MAX_SUM_LEN - 2)};
        }
        if (idx == 74) {
            char[] c = new char[MAX_SUM_LEN];
            c[0] = '9';
            for (int i = 1; i < MAX_SUM_LEN; i++) {
                c[i] = '0';
            }
            c[MAX_SUM_LEN - 1] = '1';
            return new TestCase[] {new TestCase(new String(c), MAX_SUM_LEN - 1)};
        }
        if (idx == 75) {
            // Maximum t = 100,000 small strings
            int t = 100_000;
            TestCase[] cases = new TestCase[t];
            for (int i = 0; i < t; i++) {
                int len = 1 + (i % 5);
                String s = randomDigits(len, rng, i % 2 == 0);
                int k = len == 1 ? 0 : rng.nextInt(len);
                cases[i] = new TestCase(s, k);
            }
            return cases;
        }
        if (idx == 76) {
            // Strictly descending cycles with k = MAX - 1
            char[] c = new char[MAX_SUM_LEN];
            for (int i = 0; i < MAX_SUM_LEN; i++) {
                c[i] = (char) ('9' - (i % 9));
            }
            return new TestCase[] {new TestCase(new String(c), MAX_SUM_LEN / 2)};
        }
        if (idx == 77) {
            char[] c = new char[MAX_SUM_LEN];
            c[0] = '1';
            for (int i = 1; i < MAX_SUM_LEN; i++) {
                c[i] = (char) ('0' + (i % 10));
            }
            return new TestCase[] {new TestCase(new String(c), 0)};
        }
        if (idx == 78) {
            // Many pops at the very end
            char[] c = new char[MAX_SUM_LEN];
            for (int i = 0; i < MAX_SUM_LEN - 1; i++) {
                c[i] = '8';
            }
            c[MAX_SUM_LEN - 1] = '1';
            return new TestCase[] {new TestCase(new String(c), MAX_SUM_LEN - 1)};
        }
        if (idx == 79) {
            char[] c = new char[MAX_SUM_LEN];
            for (int i = 0; i < MAX_SUM_LEN / 2; i++) {
                c[i] = '9';
            }
            for (int i = MAX_SUM_LEN / 2; i < MAX_SUM_LEN; i++) {
                c[i] = '0';
            }
            return new TestCase[] {new TestCase(new String(c), MAX_SUM_LEN / 2 - 1)};
        }
        String s = randomDigits(MAX_SUM_LEN, rng, idx % 2 == 0);
        int k;
        if (idx % 4 == 0) {
            k = MAX_SUM_LEN / 2;
        } else if (idx % 4 == 1) {
            k = MAX_SUM_LEN - 10 - rng.nextInt(100);
        } else if (idx % 4 == 2) {
            k = 1 + rng.nextInt(1000);
        } else {
            k = rng.nextInt(MAX_SUM_LEN);
        }
        return new TestCase[] {new TestCase(s, k)};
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

        Random rng = new Random(17650014L);
        for (int idx = 0; idx < 100; idx++) {
            TestCase[] cases = buildTest(idx, rng);
            String input = formatInput(cases);
            String output = solve(cases);
            String name = String.format("%02d.txt", idx);

            try (BufferedWriter iw = new BufferedWriter(new FileWriter(new File(inDir, "input" + name)))) {
                iw.write(input);
            }
            try (BufferedWriter ow = new BufferedWriter(new FileWriter(new File(outDir, "output" + name)))) {
                ow.write(output);
            }
        }
        System.out.println("Generated 100 testcases for Number Reduction in " + baseDir);
    }
}
