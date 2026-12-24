import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 20260404L;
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

    private static int solve(String s) {
        int n = s.length();
        int open = 0;
        int insertions = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                insertions++;
            }
        }
        return insertions + open;
    }

    private static void writeCase(Path inputDir, Path outputDir, int idx, String s) throws IOException {
        String nameIn = String.format("input%02d.txt", idx);
        String nameOut = String.format("output%02d.txt", idx);

        try (BufferedWriter bw = Files.newBufferedWriter(inputDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(s);
            bw.newLine();
        }
        try (BufferedWriter bw = Files.newBufferedWriter(outputDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            bw.write(Integer.toString(solve(s)));
            bw.newLine();
        }
    }

    private static String repeatChar(char c, int count) {
        char[] arr = new char[count];
        java.util.Arrays.fill(arr, c);
        return new String(arr);
    }

    private static String randomBrackets(int len, double openProb, Random rng) {
        char[] arr = new char[len];
        for (int i = 0; i < len; i++) {
            arr[i] = (rng.nextDouble() < openProb) ? '(' : ')';
        }
        return new String(arr);
    }

    public static void main(String[] args) throws IOException {
        Path base = resolveTestcasesDir();
        Path inputDir = base.resolve("Input");
        Path outputDir = base.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        // 00..02: Exact PDF samples
        writeCase(inputDir, outputDir, 0, "())(");
        writeCase(inputDir, outputDir, 1, "(((");
        writeCase(inputDir, outputDir, 2, "()()");

        // 03..19: Edge and base cases
        writeCase(inputDir, outputDir, 3, "(");
        writeCase(inputDir, outputDir, 4, ")");
        writeCase(inputDir, outputDir, 5, "()");
        writeCase(inputDir, outputDir, 6, ")(");
        writeCase(inputDir, outputDir, 7, "))");
        writeCase(inputDir, outputDir, 8, "((");
        writeCase(inputDir, outputDir, 9, "((()))");
        writeCase(inputDir, outputDir, 10, ")))(((");
        writeCase(inputDir, outputDir, 11, "()()()()()");
        writeCase(inputDir, outputDir, 12, ")()()()()(");
        writeCase(inputDir, outputDir, 13, repeatChar('(', 100));
        writeCase(inputDir, outputDir, 14, repeatChar(')', 100));
        for (int idx = 15; idx <= 19; idx++) {
            writeCase(inputDir, outputDir, idx, randomBrackets(20 + rng.nextInt(80), 0.5, rng));
        }

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int len = 1_000 + rng.nextInt(99_000);
            double p = (idx % 3 == 0) ? 0.25 : (idx % 3 == 1 ? 0.75 : 0.5);
            writeCase(inputDir, outputDir, idx, randomBrackets(len, p, rng));
        }

        // 70..99: Pathological and max-constraint cases
        // 70: 10^6 '(' -> 10^6
        writeCase(inputDir, outputDir, 70, repeatChar('(', MAX_LEN));
        // 71: 10^6 ')' -> 10^6
        writeCase(inputDir, outputDir, 71, repeatChar(')', MAX_LEN));
        // 72: 500,000 ')' followed by 500,000 '(' -> 10^6
        writeCase(inputDir, outputDir, 72, repeatChar(')', MAX_LEN / 2) + repeatChar('(', MAX_LEN / 2));
        // 73: 500,000 '(' followed by 500,000 ')' -> 0 (deepest valid nesting!)
        writeCase(inputDir, outputDir, 73, repeatChar('(', MAX_LEN / 2) + repeatChar(')', MAX_LEN / 2));
        // 74: Alternating ")()()...(" of length 10^6 -> 2
        {
            char[] arr = new char[MAX_LEN];
            for (int i = 0; i < MAX_LEN; i++) {
                arr[i] = (i % 2 == 0) ? ')' : '(';
            }
            writeCase(inputDir, outputDir, 74, new String(arr));
        }
        // 75..99: Large random stress cases (several at exact 10^6)
        for (int idx = 75; idx <= 99; idx++) {
            int len = (idx >= 90) ? MAX_LEN : (500_000 + rng.nextInt(500_001));
            double p = (idx % 4 == 0) ? 0.1 : (idx % 4 == 1 ? 0.9 : 0.5);
            writeCase(inputDir, outputDir, idx, randomBrackets(len, p, rng));
        }
    }
}
