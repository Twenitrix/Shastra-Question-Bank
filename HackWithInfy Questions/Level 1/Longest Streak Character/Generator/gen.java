import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 20260202L;
    private static final int MAX_LEN = 1_000_000;

    private static Path resolveTestcasesDir() {
        Path direct = Paths.get("Testcases");
        if (Files.isDirectory(direct)) {
            return direct;
        }
        Path parent = Paths.get("..", "Testcases");
        if (Files.isDirectory(parent)) {
            return parent;
        }
        Path cwdName = Paths.get("").toAbsolutePath().getFileName();
        if (cwdName != null && "Generator".equals(cwdName.toString())) {
            return parent;
        }
        return direct;
    }

    private static String solve(String s) {
        int n = s.length();
        char bestChar = s.charAt(0);
        int bestLen = 1;
        char curChar = bestChar;
        int curLen = 1;
        for (int i = 1; i < n; i++) {
            char c = s.charAt(i);
            if (c == curChar) {
                curLen++;
            } else {
                curChar = c;
                curLen = 1;
            }
            if (curLen > bestLen) {
                bestLen = curLen;
                bestChar = curChar;
            }
        }
        return bestChar + " " + bestLen;
    }

    private static void writeCase(Path inputDir, Path outputDir, int idx, String s) throws IOException {
        String nameIn = String.format("input%02d.txt", idx);
        String nameOut = String.format("output%02d.txt", idx);

        try (BufferedWriter bw = Files.newBufferedWriter(inputDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(s);
            bw.newLine();
        }
        try (BufferedWriter bw = Files.newBufferedWriter(outputDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            bw.write(solve(s));
            bw.newLine();
        }
    }

    private static String repeatChar(char c, int count) {
        char[] arr = new char[count];
        java.util.Arrays.fill(arr, c);
        return new String(arr);
    }

    private static String makeRuns(int totalLen, int maxRun, int alphabetSize, Random rng) {
        StringBuilder sb = new StringBuilder(totalLen);
        int prev = -1;
        while (sb.length() < totalLen) {
            int chIdx = rng.nextInt(alphabetSize);
            if (alphabetSize > 1 && chIdx == prev) {
                chIdx = (chIdx + 1 + rng.nextInt(alphabetSize - 1)) % alphabetSize;
            }
            prev = chIdx;
            int run = 1 + rng.nextInt(maxRun);
            int take = Math.min(run, totalLen - sb.length());
            char ch = (char) ('a' + chIdx);
            for (int k = 0; k < take; k++) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        Path base = resolveTestcasesDir();
        Path inputDir = base.resolve("Input");
        Path outputDir = base.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        // 00..02: Exact PDF samples
        writeCase(inputDir, outputDir, 0, "aabbbcc");
        writeCase(inputDir, outputDir, 1, "abc");
        writeCase(inputDir, outputDir, 2, "zzzzzzaaaaaa");

        // 03..19: Edge and base cases
        writeCase(inputDir, outputDir, 3, "a");
        writeCase(inputDir, outputDir, 4, "z");
        writeCase(inputDir, outputDir, 5, "aa");
        writeCase(inputDir, outputDir, 6, "ba");
        writeCase(inputDir, outputDir, 7, "zyxwvutsrqponmlkjihgfedcba");
        writeCase(inputDir, outputDir, 8, "abababababab");
        writeCase(inputDir, outputDir, 9, "aabbaaccaadd");
        writeCase(inputDir, outputDir, 10, "abbbbbbbbbc");
        writeCase(inputDir, outputDir, 11, "x" + repeatChar('y', 50) + repeatChar('z', 50));
        writeCase(inputDir, outputDir, 12, repeatChar('m', 100));
        writeCase(inputDir, outputDir, 13, "a" + repeatChar('b', 99));
        writeCase(inputDir, outputDir, 14, repeatChar('c', 99) + "d");
        for (int idx = 15; idx <= 19; idx++) {
            writeCase(inputDir, outputDir, idx, makeRuns(50 + rng.nextInt(200), 10, 5, rng));
        }

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int len = 1_000 + rng.nextInt(99_000);
            int maxRun = (idx % 3 == 0) ? 1 : (idx % 3 == 1 ? 50 : 1_000);
            int alpha = (idx % 2 == 0) ? 26 : 3;
            writeCase(inputDir, outputDir, idx, makeRuns(len, maxRun, alpha, rng));
        }

        // 70..99: Pathological and max-constraint cases
        // 70: All identical 10^6 'q'
        writeCase(inputDir, outputDir, 70, repeatChar('q', MAX_LEN));
        // 71: Two equal halves of length 500,000 (tie-break earliest)
        writeCase(inputDir, outputDir, 71, repeatChar('z', MAX_LEN / 2) + repeatChar('a', MAX_LEN / 2));
        // 72: Alternating 10^6 (streak = 1)
        {
            char[] arr = new char[MAX_LEN];
            for (int i = 0; i < MAX_LEN; i++) {
                arr[i] = (char) ('a' + (i % 26));
            }
            writeCase(inputDir, outputDir, 72, new String(arr));
        }
        // 73: Increasing run lengths 1, 2, 3, ... up to total 10^6 (longest at very end)
        {
            StringBuilder sb = new StringBuilder(MAX_LEN);
            int run = 1;
            int ch = 0;
            while (sb.length() < MAX_LEN) {
                int take = Math.min(run, MAX_LEN - sb.length());
                char c = (char) ('a' + (ch % 26));
                for (int k = 0; k < take; k++) {
                    sb.append(c);
                }
                run++;
                ch++;
            }
            writeCase(inputDir, outputDir, 73, sb.toString());
        }
        // 74: Longest streak at very end after alternating prefix
        {
            StringBuilder sb = new StringBuilder(MAX_LEN);
            for (int i = 0; i < MAX_LEN - 500; i++) {
                sb.append((i % 2 == 0) ? 'a' : 'b');
            }
            for (int i = 0; i < 500; i++) {
                sb.append('k');
            }
            writeCase(inputDir, outputDir, 74, sb.toString());
        }
        // 75..99: Max-length random run stress cases (several at exact 10^6)
        for (int idx = 75; idx <= 99; idx++) {
            int len = (idx >= 90) ? MAX_LEN : (500_000 + rng.nextInt(500_001));
            int maxRun = (idx % 4 == 0) ? 5 : (idx % 4 == 1 ? 200 : (idx % 4 == 2 ? 5_000 : 50_000));
            int alpha = (idx % 2 == 0) ? 26 : 2;
            writeCase(inputDir, outputDir, idx, makeRuns(len, maxRun, alpha, rng));
        }
    }
}
