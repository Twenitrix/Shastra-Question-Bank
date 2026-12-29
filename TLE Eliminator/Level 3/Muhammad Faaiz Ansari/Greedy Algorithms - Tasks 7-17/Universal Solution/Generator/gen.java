import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final int MAX_SUM = 200_000;
    private static final int MAX_T = 1000;
    private static final char[] RPS = {'R', 'P', 'S'};

    private static String solve(String s) {
        int r = 0;
        int p = 0;
        int sc = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'R') {
                r++;
            } else if (c == 'P') {
                p++;
            } else {
                sc++;
            }
        }
        char ans = 'P';
        int best = r;
        if (p > best) {
            best = p;
            ans = 'S';
        }
        if (sc > best) {
            ans = 'R';
        }
        char[] buf = new char[s.length()];
        Arrays.fill(buf, ans);
        return new String(buf);
    }

    private static String randomRPS(Random rng, int len, int wR, int wP, int wS) {
        int total = wR + wP + wS;
        char[] arr = new char[len];
        for (int i = 0; i < len; i++) {
            int x = rng.nextInt(total);
            if (x < wR) {
                arr[i] = 'R';
            } else if (x < wR + wP) {
                arr[i] = 'P';
            } else {
                arr[i] = 'S';
            }
        }
        return new String(arr);
    }

    private static String repeatChar(char c, int len) {
        char[] arr = new char[len];
        Arrays.fill(arr, c);
        return new String(arr);
    }

    private static String repeatStr(String unit, int len) {
        StringBuilder sb = new StringBuilder(len);
        while (sb.length() + unit.length() <= len) {
            sb.append(unit);
        }
        if (sb.length() < len) {
            sb.append(unit, 0, len - sb.length());
        }
        return sb.toString();
    }

    private static void writeCase(File inDir, File outDir, int idx, String[] cases) throws IOException {
        String name = String.format("%02d.txt", idx);
        try (BufferedOutputStream inBos = new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + name)), 1 << 16);
             BufferedOutputStream outBos = new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + name)), 1 << 16)) {
            inBos.write((cases.length + "\n").getBytes(StandardCharsets.US_ASCII));
            for (String s : cases) {
                inBos.write(s.getBytes(StandardCharsets.US_ASCII));
                inBos.write('\n');
                outBos.write(solve(s).getBytes(StandardCharsets.US_ASCII));
                outBos.write('\n');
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

        Random rng = new Random(1380_000_002L);

        // 00..19: Sample and edge/base cases
        writeCase(inDir, outDir, 0, new String[]{"R", "S", "RPS"});
        writeCase(inDir, outDir, 1, new String[]{"R"});
        writeCase(inDir, outDir, 2, new String[]{"P"});
        writeCase(inDir, outDir, 3, new String[]{"S"});
        writeCase(inDir, outDir, 4, new String[]{"RP"});
        writeCase(inDir, outDir, 5, new String[]{"PS"});
        writeCase(inDir, outDir, 6, new String[]{"RS"});
        writeCase(inDir, outDir, 7, new String[]{"RR", "PP", "SS"});
        writeCase(inDir, outDir, 8, new String[]{"RRP", "RPP", "PSS", "PPS", "RRS", "RSS"});
        writeCase(inDir, outDir, 9, new String[]{"RRPSS", "RRPPS", "PPSSR"});
        writeCase(inDir, outDir, 10, new String[]{"RRRRRRRRRR", "PPPPPPPPPP", "SSSSSSSSSS"});
        writeCase(inDir, outDir, 11, new String[]{"RPSRPSRPS", "PSRSPSRPS", "SRPSRP"});
        writeCase(inDir, outDir, 12, new String[]{repeatStr("RP", 25), repeatStr("PS", 25), repeatStr("RS", 25)});
        writeCase(inDir, outDir, 13, new String[]{"RRPPSS", "RRRPPPSSS", "RRRRPPPPSSSS"});
        writeCase(inDir, outDir, 14, new String[]{"R", "P", "S", "RP", "PS", "RS", "PR", "SP", "SR"});
        writeCase(inDir, outDir, 15, new String[]{repeatChar('R', 99) + "P", repeatChar('P', 99) + "S", repeatChar('S', 99) + "R"});
        writeCase(inDir, outDir, 16, new String[]{repeatStr("R", 50) + repeatStr("P", 51)});
        writeCase(inDir, outDir, 17, new String[]{repeatStr("P", 50) + repeatStr("S", 51)});
        writeCase(inDir, outDir, 18, new String[]{repeatStr("S", 50) + repeatStr("R", 51)});
        writeCase(inDir, outDir, 19, new String[]{repeatChar('P', 100) + repeatChar('S', 100) + repeatChar('R', 100)});

        // 20..69: Mid-range random stress cases
        for (int tc = 20; tc < 70; tc++) {
            int mode = tc % 5;
            if (mode == 0) {
                // Uniform random
                int t = 1 + rng.nextInt(30);
                String[] arr = new String[t];
                for (int i = 0; i < t; i++) {
                    arr[i] = randomRPS(rng, 10 + rng.nextInt(400), 1, 1, 1);
                }
                writeCase(inDir, outDir, tc, arr);
            } else if (mode == 1) {
                // Biased toward R, P, or S
                int t = 5 + rng.nextInt(25);
                String[] arr = new String[t];
                for (int i = 0; i < t; i++) {
                    int b = rng.nextInt(3);
                    arr[i] = randomRPS(rng, 20 + rng.nextInt(500), b == 0 ? 5 : 1, b == 1 ? 5 : 1, b == 2 ? 5 : 1);
                }
                writeCase(inDir, outDir, tc, arr);
            } else if (mode == 2) {
                // Near-tie distribution
                int n = 5000 + rng.nextInt(20_000);
                writeCase(inDir, outDir, tc, new String[]{randomRPS(rng, n, 100, 101, 100)});
            } else if (mode == 3) {
                // Two letters only
                int t = 10 + rng.nextInt(40);
                String[] arr = new String[t];
                for (int i = 0; i < t; i++) {
                    int skip = rng.nextInt(3);
                    arr[i] = randomRPS(rng, 5 + rng.nextInt(300), skip == 0 ? 0 : 1, skip == 1 ? 0 : 1, skip == 2 ? 0 : 1);
                }
                writeCase(inDir, outDir, tc, arr);
            } else {
                // Random cyclic patterns
                int t = 1 + rng.nextInt(15);
                String[] arr = new String[t];
                for (int i = 0; i < t; i++) {
                    int unitLen = 3 + rng.nextInt(15);
                    arr[i] = repeatStr(randomRPS(rng, unitLen, 1, 1, 1), 100 + rng.nextInt(2000));
                }
                writeCase(inDir, outDir, tc, arr);
            }
        }

        // 70..99: Max constraint & pathological stress cases
        for (int tc = 70; tc < 100; tc++) {
            if (tc < 75) {
                // Single max length random
                writeCase(inDir, outDir, tc, new String[]{randomRPS(rng, MAX_SUM, 1, 1, 1)});
            } else if (tc == 75) {
                writeCase(inDir, outDir, tc, new String[]{repeatChar('R', MAX_SUM)});
            } else if (tc == 76) {
                writeCase(inDir, outDir, tc, new String[]{repeatChar('P', MAX_SUM)});
            } else if (tc == 77) {
                writeCase(inDir, outDir, tc, new String[]{repeatChar('S', MAX_SUM)});
            } else if (tc == 78) {
                // Exact 3-way tie at max size (199998)
                writeCase(inDir, outDir, tc, new String[]{repeatStr("RPS", 199_998)});
            } else if (tc == 79) {
                // Exact R-P tie beating S by 1
                writeCase(inDir, outDir, tc, new String[]{repeatChar('R', 99_999) + repeatChar('P', 99_999) + "SS"});
            } else if (tc == 80) {
                // Exact P-S tie beating R
                writeCase(inDir, outDir, tc, new String[]{repeatChar('P', 99_999) + repeatChar('S', 99_999) + "RR"});
            } else if (tc == 81) {
                // Exact R-S tie beating P
                writeCase(inDir, outDir, tc, new String[]{repeatChar('R', 99_999) + repeatChar('S', 99_999) + "PP"});
            } else if (tc == 82) {
                // R wins by exactly 1
                writeCase(inDir, outDir, tc, new String[]{repeatChar('R', 100_000) + repeatChar('P', 99_999)});
            } else if (tc == 83) {
                // P wins by exactly 1
                writeCase(inDir, outDir, tc, new String[]{repeatChar('P', 100_000) + repeatChar('S', 99_999)});
            } else if (tc == 84) {
                // S wins by exactly 1
                writeCase(inDir, outDir, tc, new String[]{repeatChar('S', 100_000) + repeatChar('R', 99_999)});
            } else if (tc < 90) {
                // t = 1000, each |s| = 200 (sum = 200000)
                String[] arr = new String[MAX_T];
                for (int i = 0; i < MAX_T; i++) {
                    arr[i] = randomRPS(rng, 200, 1, 1, 1);
                }
                writeCase(inDir, outDir, tc, arr);
            } else if (tc < 95) {
                // t = 1000, each |s| = 1 (minimum string length, max t)
                String[] arr = new String[MAX_T];
                for (int i = 0; i < MAX_T; i++) {
                    arr[i] = String.valueOf(RPS[rng.nextInt(3)]);
                }
                writeCase(inDir, outDir, tc, arr);
            } else {
                // Mixed huge string + 999 tiny strings
                String[] arr = new String[MAX_T];
                arr[0] = randomRPS(rng, MAX_SUM - 999, 10, 10 + (tc % 2), 10 + ((tc + 1) % 2));
                for (int i = 1; i < MAX_T; i++) {
                    arr[i] = String.valueOf(RPS[i % 3]);
                }
                writeCase(inDir, outDir, tc, arr);
            }
        }
    }
}
