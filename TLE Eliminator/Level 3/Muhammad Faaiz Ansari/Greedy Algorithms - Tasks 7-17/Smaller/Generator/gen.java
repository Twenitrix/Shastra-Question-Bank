import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class gen {
    private static final int MAX_Q_SUM = 100_000;
    private static final int MAX_X_SUM = 500_000;
    private static final int MAX_K = 100_000;

    private static final class Query {
        final int d;
        final int k;
        final String x;

        Query(int d, int k, String x) {
            this.d = d;
            this.k = k;
            this.x = x;
        }
    }

    private static String repeatChar(char c, int len) {
        char[] arr = new char[len];
        Arrays.fill(arr, c);
        return new String(arr);
    }

    private static String randomStr(Random rng, int len, int alpha) {
        char[] arr = new char[len];
        for (int i = 0; i < len; i++) {
            arr[i] = (char) ('a' + rng.nextInt(alpha));
        }
        return new String(arr);
    }

    private static void writeCase(File inDir, File outDir, int idx, List<List<Query>> tests) throws IOException {
        String name = String.format("%02d.txt", idx);
        try (BufferedOutputStream inBos = new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + name)), 1 << 16);
             BufferedOutputStream outBos = new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + name)), 1 << 16)) {
            inBos.write((tests.size() + "\n").getBytes(StandardCharsets.US_ASCII));
            StringBuilder sbIn = new StringBuilder(1 << 14);
            StringBuilder sbOut = new StringBuilder(1 << 12);

            for (List<Query> qs : tests) {
                sbIn.append(qs.size()).append('\n');
                long lenS = 1L;
                long lenT = 1L;
                boolean otherS = false;
                boolean otherT = false;
                for (Query q : qs) {
                    sbIn.append(q.d).append(' ').append(q.k).append(' ').append(q.x).append('\n');
                    boolean hasOther = false;
                    for (int j = 0; j < q.x.length(); j++) {
                        if (q.x.charAt(j) != 'a') {
                            hasOther = true;
                            break;
                        }
                    }
                    long add = (long) q.k * q.x.length();
                    if (q.d == 1) {
                        lenS += add;
                        if (hasOther) {
                            otherS = true;
                        }
                    } else {
                        lenT += add;
                        if (hasOther) {
                            otherT = true;
                        }
                    }
                    sbOut.append((otherT || (!otherS && lenS < lenT)) ? "YES\n" : "NO\n");
                    if (sbIn.length() > (1 << 15)) {
                        inBos.write(sbIn.toString().getBytes(StandardCharsets.US_ASCII));
                        sbIn.setLength(0);
                    }
                    if (sbOut.length() > (1 << 14)) {
                        outBos.write(sbOut.toString().getBytes(StandardCharsets.US_ASCII));
                        sbOut.setLength(0);
                    }
                }
            }
            if (sbIn.length() > 0) {
                inBos.write(sbIn.toString().getBytes(StandardCharsets.US_ASCII));
            }
            if (sbOut.length() > 0) {
                outBos.write(sbOut.toString().getBytes(StandardCharsets.US_ASCII));
            }
        }
    }

    private static List<List<Query>> singleTest(List<Query> qs) {
        List<List<Query>> res = new ArrayList<>(1);
        res.add(qs);
        return res;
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

        Random rng = new Random(1742_000_006L);

        // 00: Sample-style multi-testcase
        {
            List<List<Query>> tests = new ArrayList<>();
            tests.add(Arrays.asList(
                    new Query(2, 1, "aa"),
                    new Query(1, 2, "a"),
                    new Query(2, 3, "a"),
                    new Query(1, 2, "b"),
                    new Query(2, 3, "abca")
            ));
            tests.add(Arrays.asList(
                    new Query(1, 5, "m"),
                    new Query(2, 4, "d")
            ));
            tests.add(Arrays.asList(new Query(1, 100_000, "z")));
            writeCase(inDir, outDir, 0, tests);
        }

        // 01..19: Edge, base, tricky char ordering, and 32-bit overflow cases
        writeCase(inDir, outDir, 1, singleTest(Arrays.asList(new Query(1, 1, "a"))));
        writeCase(inDir, outDir, 2, singleTest(Arrays.asList(new Query(2, 1, "a"))));
        writeCase(inDir, outDir, 3, singleTest(Arrays.asList(new Query(1, 1, "b"))));
        writeCase(inDir, outDir, 4, singleTest(Arrays.asList(new Query(2, 1, "b"))));
        writeCase(inDir, outDir, 5, singleTest(Arrays.asList(new Query(1, 1, "a"), new Query(2, 1, "a"))));
        writeCase(inDir, outDir, 6, singleTest(Arrays.asList(new Query(2, 1, "a"), new Query(1, 1, "a"))));
        writeCase(inDir, outDir, 7, singleTest(Arrays.asList(new Query(1, 1, "z"), new Query(2, 1, "b"))));
        writeCase(inDir, outDir, 8, singleTest(Arrays.asList(new Query(2, 1, "b"), new Query(1, 100_000, "zzzzz"))));
        writeCase(inDir, outDir, 9, singleTest(Arrays.asList(new Query(2, 1, "z"), new Query(1, 1, "z"), new Query(1, 10, "a"))));
        writeCase(inDir, outDir, 10, singleTest(Arrays.asList(
                new Query(1, 1, "aaaaab"),
                new Query(2, 1, "aaaaaa"),
                new Query(2, 1, "aaaaac")
        )));
        // Overflow: lenS and lenT exceed Integer.MAX_VALUE (~2.14e9)
        writeCase(inDir, outDir, 11, singleTest(Arrays.asList(
                new Query(2, 100_000, repeatChar('a', 30_000)),
                new Query(1, 100_000, repeatChar('a', 30_000)),
                new Query(2, 1, "a")
        )));
        writeCase(inDir, outDir, 12, singleTest(Arrays.asList(
                new Query(2, 100_000, repeatChar('a', 50_000)),
                new Query(1, 100_000, repeatChar('a', 50_001)),
                new Query(2, 1, "aa")
        )));
        writeCase(inDir, outDir, 13, singleTest(Arrays.asList(
                new Query(1, 100_000, repeatChar('a', 25_000)),
                new Query(2, 100_000, repeatChar('a', 25_000)),
                new Query(2, 100_000, repeatChar('a', 25_000)),
                new Query(1, 100_000, repeatChar('a', 25_000))
        )));
        writeCase(inDir, outDir, 14, singleTest(Arrays.asList(
                new Query(1, 100_000, repeatChar('a', 40_000)),
                new Query(1, 100_000, repeatChar('a', 40_000)),
                new Query(2, 100_000, repeatChar('a', 80_000))
        )));
        writeCase(inDir, outDir, 15, singleTest(Arrays.asList(
                new Query(1, 1, repeatChar('a', 100) + "b"),
                new Query(2, 1, repeatChar('a', 1000))
        )));
        writeCase(inDir, outDir, 16, singleTest(Arrays.asList(
                new Query(2, 1, repeatChar('a', 100) + "b"),
                new Query(1, 100_000, repeatChar('z', 100))
        )));
        writeCase(inDir, outDir, 17, singleTest(Arrays.asList(
                new Query(1, 5, "a"), new Query(2, 5, "a"),
                new Query(2, 1, "a"), new Query(1, 1, "a"),
                new Query(1, 1, "b"), new Query(2, 1, "b")
        )));
        writeCase(inDir, outDir, 18, singleTest(Arrays.asList(
                new Query(1, 10, "a"), new Query(2, 10, "a"),
                new Query(2, 1, "aa"), new Query(1, 3, "a"),
                new Query(2, 2, "a")
        )));
        {
            List<List<Query>> tests = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                tests.add(Arrays.asList(
                        new Query(1, i + 1, "a"),
                        new Query(2, i + 1, "a"),
                        new Query(i % 2 == 0 ? 1 : 2, 1, String.valueOf((char) ('a' + (i % 5))))
                ));
            }
            writeCase(inDir, outDir, 19, tests);
        }

        // 20..69: Mid-range random stress tests
        for (int tc = 20; tc < 70; tc++) {
            int mode = tc % 5;
            List<List<Query>> tests = new ArrayList<>();
            if (mode == 0) {
                // Only 'a's, testing exact length comparison toggling YES/NO
                int t = 1 + rng.nextInt(15);
                for (int ti = 0; ti < t; ti++) {
                    int q = 10 + rng.nextInt(200);
                    List<Query> qs = new ArrayList<>(q);
                    for (int i = 0; i < q; i++) {
                        int d = 1 + rng.nextInt(2);
                        int k = 1 + rng.nextInt(MAX_K);
                        int xLen = 1 + rng.nextInt(10);
                        qs.add(new Query(d, k, repeatChar('a', xLen)));
                    }
                    tests.add(qs);
                }
            } else if (mode == 1) {
                // Mostly 'a's with rare non-'a' at end of x
                int t = 1 + rng.nextInt(20);
                for (int ti = 0; ti < t; ti++) {
                    int q = 20 + rng.nextInt(150);
                    List<Query> qs = new ArrayList<>(q);
                    for (int i = 0; i < q; i++) {
                        int d = 1 + rng.nextInt(2);
                        int k = 1 + rng.nextInt(MAX_K);
                        int xLen = 1 + rng.nextInt(15);
                        String x = repeatChar('a', xLen);
                        if (rng.nextInt(40) == 0) {
                            char c = (char) ('b' + rng.nextInt(25));
                            x = x.substring(0, xLen - 1) + c;
                        }
                        qs.add(new Query(d, k, x));
                    }
                    tests.add(qs);
                }
            } else if (mode == 2) {
                // Full alphabet random strings
                int t = 5 + rng.nextInt(30);
                for (int ti = 0; ti < t; ti++) {
                    int q = 5 + rng.nextInt(60);
                    List<Query> qs = new ArrayList<>(q);
                    for (int i = 0; i < q; i++) {
                        qs.add(new Query(1 + rng.nextInt(2), 1 + rng.nextInt(MAX_K), randomStr(rng, 1 + rng.nextInt(20), 26)));
                    }
                    tests.add(qs);
                }
            } else if (mode == 3) {
                // Close length race (both only 'a', k small and equal)
                int q = 500 + rng.nextInt(2000);
                List<Query> qs = new ArrayList<>(q);
                for (int i = 0; i < q; i++) {
                    int d = 1 + rng.nextInt(2);
                    int k = 1 + rng.nextInt(5);
                    int xLen = 1 + rng.nextInt(5);
                    qs.add(new Query(d, k, repeatChar('a', xLen)));
                }
                tests.add(qs);
            } else {
                // Large strings x with small q
                int q = 10 + rng.nextInt(40);
                List<Query> qs = new ArrayList<>(q);
                for (int i = 0; i < q; i++) {
                    int xLen = 100 + rng.nextInt(2000);
                    String x = (rng.nextInt(5) == 0) ? (repeatChar('a', xLen - 1) + (char) ('b' + rng.nextInt(25))) : repeatChar('a', xLen);
                    qs.add(new Query(1 + rng.nextInt(2), 1 + rng.nextInt(MAX_K), x));
                }
                tests.add(qs);
            }
            writeCase(inDir, outDir, tc, tests);
        }

        // 70..99: Max constraint & pathological stress cases
        for (int tc = 70; tc < 100; tc++) {
            List<List<Query>> tests = new ArrayList<>();
            if (tc < 75) {
                // Single test case q = 100000, x = "a", oscillating lengths
                List<Query> qs = new ArrayList<>(MAX_Q_SUM);
                for (int i = 0; i < MAX_Q_SUM; i++) {
                    int d = (i % 2 == 0) ? 2 : 1;
                    int k = (i % 4 == 0) ? 1001 + (tc - 70) : 1000;
                    qs.add(new Query(d, k, "a"));
                }
                tests.add(qs);
            } else if (tc < 80) {
                // q = 100000, x = "a", overflow race with k up to 100000
                List<Query> qs = new ArrayList<>(MAX_Q_SUM);
                for (int i = 0; i < MAX_Q_SUM; i++) {
                    int d = (i % 2 == 0) ? 1 : 2;
                    int k = MAX_K - (rng.nextInt(3));
                    qs.add(new Query(d, k, "a"));
                }
                tests.add(qs);
            } else if (tc < 85) {
                // q = 5, |x| = 100000 (sum |x| = 500000), max overflow
                List<Query> qs = new ArrayList<>(5);
                String bigA = repeatChar('a', 100_000);
                qs.add(new Query(2, MAX_K, bigA));
                qs.add(new Query(1, MAX_K, bigA));
                qs.add(new Query(1, MAX_K, bigA));
                qs.add(new Query(2, MAX_K, bigA));
                String last = (tc == 80) ? (repeatChar('a', 99_999) + "b") : bigA;
                qs.add(new Query(2, MAX_K, last));
                tests.add(qs);
            } else if (tc < 90) {
                // q = 100000, x = "a" for 99999 queries then "b" at very end
                List<Query> qs = new ArrayList<>(MAX_Q_SUM);
                for (int i = 0; i < MAX_Q_SUM - 1; i++) {
                    qs.add(new Query(1 + rng.nextInt(2), 1 + rng.nextInt(MAX_K), "a"));
                }
                qs.add(new Query(tc % 2 == 0 ? 2 : 1, 1, "b"));
                tests.add(qs);
            } else if (tc < 95) {
                // t = 10000, q = 10 each (sum q = 100000)
                for (int ti = 0; ti < 10_000; ti++) {
                    List<Query> qs = new ArrayList<>(10);
                    for (int i = 0; i < 10; i++) {
                        int d = 1 + rng.nextInt(2);
                        int k = 1 + rng.nextInt(MAX_K);
                        String x = (rng.nextInt(8) == 0) ? String.valueOf((char) ('b' + rng.nextInt(25))) : "a";
                        qs.add(new Query(d, k, x));
                    }
                    tests.add(qs);
                }
            } else {
                // Mixed sum |x| = 500000 with q = 100000 (each x len 5)
                List<Query> qs = new ArrayList<>(MAX_Q_SUM);
                for (int i = 0; i < MAX_Q_SUM; i++) {
                    int d = 1 + rng.nextInt(2);
                    int k = 1 + rng.nextInt(MAX_K);
                    String x = (i == MAX_Q_SUM - 1) ? "aaaaz" : (rng.nextInt(1000) == 0 && i > 50_000 ? "aaaba" : "aaaaa");
                    qs.add(new Query(d, k, x));
                }
                tests.add(qs);
            }
            writeCase(inDir, outDir, tc, tests);
        }
    }
}
