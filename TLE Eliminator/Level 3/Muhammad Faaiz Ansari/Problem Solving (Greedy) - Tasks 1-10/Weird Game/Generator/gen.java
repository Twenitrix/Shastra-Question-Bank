import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 29301L;
    private static final int NUM_CASES = 100;

    static String solve(String s, String t) {
        int c11 = 0;
        int c10 = 0;
        int c01 = 0;
        int total = s.length();
        for (int i = 0; i < total; i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (a == '1') {
                if (b == '1') {
                    c11++;
                } else {
                    c10++;
                }
            } else if (b == '1') {
                c01++;
            }
        }

        int p1 = (c11 + 1) / 2;
        int p2 = c11 / 2;
        int turn = c11 & 1;

        if (c10 > c01) {
            int rem = c10 - c01;
            p1 += (rem + 1 - turn) / 2;
        } else if (c01 > c10) {
            int rem = c01 - c10;
            p2 += (rem + turn) / 2;
        }

        if (p1 > p2) {
            return "First\n";
        } else if (p2 > p1) {
            return "Second\n";
        } else {
            return "Draw\n";
        }
    }

    static String[] buildByCounts(Random rng, int c11, int c10, int c01, int c00, boolean shuffle) {
        int total = c11 + c10 + c01 + c00;
        char[] s = new char[total];
        char[] t = new char[total];
        int idx = 0;
        for (int i = 0; i < c11; i++) {
            s[idx] = '1';
            t[idx] = '1';
            idx++;
        }
        for (int i = 0; i < c10; i++) {
            s[idx] = '1';
            t[idx] = '0';
            idx++;
        }
        for (int i = 0; i < c01; i++) {
            s[idx] = '0';
            t[idx] = '1';
            idx++;
        }
        for (int i = 0; i < c00; i++) {
            s[idx] = '0';
            t[idx] = '0';
            idx++;
        }
        if (shuffle) {
            for (int i = total - 1; i > 0; i--) {
                int j = rng.nextInt(i + 1);
                char ts = s[i];
                s[i] = s[j];
                s[j] = ts;
                char tt = t[i];
                t[i] = t[j];
                t[j] = tt;
            }
        }
        return new String[]{new String(s), new String(t)};
    }

    static String[] buildRandom(Random rng, int n, int w11, int w10, int w01, int w00) {
        int total = 2 * n;
        int sum = w11 + w10 + w01 + w00;
        char[] s = new char[total];
        char[] t = new char[total];
        for (int i = 0; i < total; i++) {
            int r = rng.nextInt(sum);
            if (r < w11) {
                s[i] = '1';
                t[i] = '1';
            } else if (r < w11 + w10) {
                s[i] = '1';
                t[i] = '0';
            } else if (r < w11 + w10 + w01) {
                s[i] = '0';
                t[i] = '1';
            } else {
                s[i] = '0';
                t[i] = '0';
            }
        }
        return new String[]{new String(s), new String(t)};
    }

    public static void main(String[] args) throws IOException {
        Path outRoot = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inDir = outRoot.resolve("Input");
        Path outDir = outRoot.resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(SEED);
        String[] pairs2 = {"00", "01", "10", "11"};

        for (int tc = 0; tc < NUM_CASES; tc++) {
            int n;
            String s;
            String t;

            if (tc == 0) {
                n = 2;
                s = "0111";
                t = "0001";
            } else if (tc == 1) {
                n = 3;
                s = "110110";
                t = "001001";
            } else if (tc >= 2 && tc <= 17) {
                int idx = tc - 2;
                n = 1;
                s = pairs2[idx / 4];
                t = pairs2[idx % 4];
            } else if (tc == 18) {
                n = 2;
                s = "1100";
                t = "1100";
            } else if (tc == 19) {
                n = 2;
                s = "1110";
                t = "1110";
            } else if (tc < 70) {
                n = 2 + rng.nextInt(49999);
                int total = 2 * n;
                int mode = tc % 6;
                String[] st;
                if (mode == 0) {
                    st = buildRandom(rng, n, 1, 1, 1, 1);
                } else if (mode == 1) {
                    int c11 = rng.nextInt(Math.max(1, total / 2));
                    int rem = total - c11;
                    int c10 = rem / 2;
                    int c01 = rem / 2;
                    int c00 = rem - c10 - c01;
                    st = buildByCounts(rng, c11, c10, c01, c00, true);
                } else if (mode == 2) {
                    int c11 = rng.nextInt(Math.max(1, total / 3));
                    int rem = total - c11;
                    int base = Math.max(0, (rem - 2) / 2);
                    int c10 = base;
                    int c01 = Math.min(rem - c10, base + 1);
                    int c00 = rem - c10 - c01;
                    st = buildByCounts(rng, c11, c10, c01, c00, true);
                } else if (mode == 3) {
                    int c11 = rng.nextInt(Math.max(1, total / 3));
                    int rem = total - c11;
                    int base = Math.max(0, (rem - 3) / 2);
                    int c10 = base;
                    int c01 = Math.min(rem - c10, base + 2);
                    int c00 = rem - c10 - c01;
                    st = buildByCounts(rng, c11, c10, c01, c00, true);
                } else if (mode == 4) {
                    st = buildRandom(rng, n, 3, 1, 2, 4);
                } else {
                    st = buildRandom(rng, n, 0, 1, 2, 1);
                }
                s = st[0];
                t = st[1];
            } else {
                String[] st;
                switch (tc) {
                    case 70: n = 100000; st = buildByCounts(rng, 0, 0, 0, 200000, false); break;
                    case 71: n = 100000; st = buildByCounts(rng, 200000, 0, 0, 0, false); break;
                    case 72: n = 100000; st = buildByCounts(rng, 199999, 0, 0, 1, false); break;
                    case 73: n = 100000; st = buildByCounts(rng, 0, 200000, 0, 0, false); break;
                    case 74: n = 100000; st = buildByCounts(rng, 0, 0, 200000, 0, false); break;
                    case 75: n = 100000; st = buildByCounts(rng, 0, 100000, 100000, 0, false); break;
                    case 76: n = 100000; st = buildByCounts(rng, 0, 99999, 100000, 1, false); break;
                    case 77: n = 100000; st = buildByCounts(rng, 0, 99999, 100001, 0, false); break;
                    case 78: n = 100000; st = buildByCounts(rng, 0, 99998, 100001, 1, false); break;
                    case 79: n = 100000; st = buildByCounts(rng, 1, 99999, 100000, 0, false); break;
                    case 80: n = 100000; st = buildByCounts(rng, 1, 99998, 100001, 0, false); break;
                    case 81: n = 100000; st = buildByCounts(rng, 1, 99998, 100000, 1, false); break;
                    case 82: n = 100000; st = buildByCounts(rng, 2, 99998, 100000, 0, false); break;
                    case 83: n = 100000; st = buildByCounts(rng, 2, 99997, 100000, 1, false); break;
                    case 84: n = 100000; st = buildByCounts(rng, 100000, 50000, 50000, 0, false); break;
                    case 85: n = 100000; st = buildByCounts(rng, 100001, 49999, 50000, 0, false); break;
                    case 86: n = 100000; st = buildByCounts(rng, 100000, 49999, 50001, 0, false); break;
                    case 87: n = 100000; st = buildByCounts(rng, 100001, 49998, 50001, 0, false); break;
                    case 88: n = 100000; st = buildByCounts(rng, 1, 0, 1, 199998, true); break;
                    case 89: n = 100000; st = buildByCounts(rng, 1, 0, 2, 199997, true); break;
                    case 90: n = 150000; st = buildRandom(rng, n, 1, 1, 1, 1); break;
                    case 91: n = 150000; st = buildRandom(rng, n, 2, 1, 2, 1); break;
                    case 92: n = 200000; st = buildByCounts(rng, 399998, 0, 2, 0, true); break;
                    case 93: n = 200000; st = buildByCounts(rng, 399999, 0, 1, 0, true); break;
                    case 94: n = 200000; st = buildByCounts(rng, 200000, 99999, 100001, 0, true); break;
                    case 95: n = 1_000_000; st = buildByCounts(rng, 2_000_000, 0, 0, 0, false); break;
                    case 96: n = 1_000_000; st = buildByCounts(rng, 1, 999_999, 1_000_000, 0, false); break;
                    case 97: n = 1_000_000; st = buildByCounts(rng, 0, 999_999, 1_000_001, 0, false); break;
                    case 98: n = 1_000_000; st = buildRandom(rng, n, 1, 1, 1, 1); break;
                    default: n = 1_000_000; st = buildByCounts(rng, 1_999_999, 0, 1, 0, false); break;
                }
                s = st[0];
                t = st[1];
            }

            if (s.length() != 2 * n || t.length() != 2 * n) {
                throw new IllegalStateException("Bad length at tc " + tc);
            }

            String out = solve(s, t);
            String name = String.format("%02d.txt", tc);

            try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                bw.write(Integer.toString(n));
                bw.write('\n');
                bw.write(s);
                bw.write('\n');
                bw.write(t);
                bw.write('\n');
            }
            try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                bw.write(out);
            }
        }
        System.out.println("Generated " + NUM_CASES + " testcases in " + outRoot.toAbsolutePath());
    }
}
