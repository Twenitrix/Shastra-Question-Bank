import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final long SEED = 77102L;
    private static final int NUM_CASES = 100;

    static String solve(int n, int k, String[] notes) {
        String[] names = new String[50];
        for (int i = 0; i < 50; i++) {
            names[i] = "" + (char) ('A' + i / 26) + (char) ('a' + i % 26);
        }
        String[] ans = new String[n];
        for (int i = 0; i < k - 1; i++) {
            ans[i] = names[i];
        }
        for (int i = 0; i <= n - k; i++) {
            if ("YES".equals(notes[i])) {
                ans[i + k - 1] = names[i + k - 1];
            } else {
                ans[i + k - 1] = ans[i];
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(ans[i]);
        }
        sb.append('\n');
        return sb.toString();
    }

    static String[] fill(int len, String val) {
        String[] arr = new String[len];
        Arrays.fill(arr, val);
        return arr;
    }

    static String[] alt(int len, boolean startYes) {
        String[] arr = new String[len];
        for (int i = 0; i < len; i++) {
            arr[i] = ((i % 2 == 0) == startYes) ? "YES" : "NO";
        }
        return arr;
    }

    static String[] blocks(int len, int blockSize, boolean startYes) {
        String[] arr = new String[len];
        for (int i = 0; i < len; i++) {
            boolean yes = ((i / blockSize) % 2 == 0) == startYes;
            arr[i] = yes ? "YES" : "NO";
        }
        return arr;
    }

    static String[] randNotes(Random rng, int len, int yesPct) {
        String[] arr = new String[len];
        for (int i = 0; i < len; i++) {
            arr[i] = (rng.nextInt(100) < yesPct) ? "YES" : "NO";
        }
        return arr;
    }

    public static void main(String[] args) throws IOException {
        Path outRoot = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inDir = outRoot.resolve("Input");
        Path outDir = outRoot.resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(SEED);

        int[] edgeN = {8, 9, 3, 2, 2, 5, 5, 5, 5, 10, 10, 10, 10, 15, 20, 20, 26, 27, 30, 12};
        int[] edgeK = {3, 8, 2, 2, 2, 2, 2, 5, 5, 3, 3, 4, 4, 5, 10, 10, 2, 2, 15, 6};
        String[][] edgeNotes = {
            {"NO", "NO", "YES", "YES", "YES", "NO"},
            {"YES", "NO"},
            {"NO", "NO"},
            {"YES"},
            {"NO"},
            fill(4, "YES"),
            fill(4, "NO"),
            {"YES"},
            {"NO"},
            alt(8, true),
            alt(8, false),
            {"NO", "NO", "NO", "YES", "YES", "YES", "YES"},
            {"YES", "YES", "YES", "NO", "NO", "NO", "NO"},
            blocks(11, 3, false),
            fill(11, "NO"),
            fill(11, "YES"),
            fill(25, "YES"),
            fill(26, "YES"),
            alt(16, false),
            {"NO", "NO", "YES", "NO", "YES", "NO", "NO"}
        };

        for (int tc = 0; tc < NUM_CASES; tc++) {
            int n;
            int k;
            String[] notes;

            if (tc < 20) {
                n = edgeN[tc];
                k = edgeK[tc];
                notes = edgeNotes[tc];
            } else if (tc < 70) {
                n = 4 + rng.nextInt(47);
                k = 2 + rng.nextInt(n - 1);
                int len = n - k + 1;
                int yesPct = (tc % 5 == 0) ? 10 : (tc % 5 == 1) ? 30 : (tc % 5 == 2) ? 50 : (tc % 5 == 3) ? 70 : 90;
                notes = randNotes(rng, len, yesPct);
            } else {
                n = 50;
                switch (tc) {
                    case 70: k = 2; notes = fill(n - k + 1, "YES"); break;
                    case 71: k = 2; notes = fill(n - k + 1, "NO"); break;
                    case 72: k = 2; notes = alt(n - k + 1, true); break;
                    case 73: k = 2; notes = alt(n - k + 1, false); break;
                    case 74: k = 2; notes = blocks(n - k + 1, 5, false); break;
                    case 75: k = 2; notes = randNotes(rng, n - k + 1, 50); break;
                    case 76: k = 50; notes = fill(1, "YES"); break;
                    case 77: k = 50; notes = fill(1, "NO"); break;
                    case 78: k = 49; notes = new String[]{"YES", "NO"}; break;
                    case 79: k = 49; notes = new String[]{"NO", "YES"}; break;
                    case 80: k = 49; notes = new String[]{"NO", "NO"}; break;
                    case 81: k = 25; notes = fill(n - k + 1, "YES"); break;
                    case 82: k = 25; notes = fill(n - k + 1, "NO"); break;
                    case 83: k = 25; notes = alt(n - k + 1, true); break;
                    case 84: k = 25; notes = alt(n - k + 1, false); break;
                    case 85: k = 25; notes = blocks(n - k + 1, 4, false); break;
                    case 86: k = 26; notes = blocks(n - k + 1, 5, true); break;
                    case 87: k = 3; notes = blocks(n - k + 1, 2, false); break;
                    case 88: k = 3; notes = blocks(n - k + 1, 3, true); break;
                    case 89: k = 4; notes = fill(n - k + 1, "NO"); break;
                    case 90: k = 4; notes = alt(n - k + 1, false); break;
                    case 91: k = 10; notes = fill(n - k + 1, "NO"); break;
                    case 92: k = 10; notes = blocks(n - k + 1, 10, false); break;
                    case 93: k = 10; notes = blocks(n - k + 1, 10, true); break;
                    case 94: k = 27; notes = fill(n - k + 1, "YES"); break;
                    case 95: k = 27; notes = randNotes(rng, n - k + 1, 20); break;
                    case 96: k = 5; notes = randNotes(rng, n - k + 1, 50); break;
                    case 97: k = 15; notes = randNotes(rng, n - k + 1, 40); break;
                    case 98: k = 35; notes = randNotes(rng, n - k + 1, 60); break;
                    default: k = 2; notes = blocks(n - k + 1, 1, false); break;
                }
            }

            String out = solve(n, k, notes);
            String name = String.format("%02d.txt", tc);

            try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                bw.write(n + " " + k + "\n");
                for (int i = 0; i < notes.length; i++) {
                    if (i > 0) {
                        bw.write(' ');
                    }
                    bw.write(notes[i]);
                }
                bw.write('\n');
            }
            try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                bw.write(out);
            }
        }
        System.out.println("Generated " + NUM_CASES + " testcases in " + outRoot.toAbsolutePath());
    }
}
