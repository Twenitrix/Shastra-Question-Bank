import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 95003L;
    private static final int NUM_CASES = 100;

    static String solve(String s) {
        int n = s.length();
        int[] end0 = new int[n];
        int sz0 = 0;
        int[] end1 = new int[n];
        int sz1 = 0;
        int[] head = new int[n];
        int[] tail = new int[n];
        int[] len = new int[n];
        int[] nxt = new int[n + 1];
        int numSeq = 0;

        for (int i = 1; i <= n; i++) {
            char c = s.charAt(i - 1);
            if (c == '0') {
                if (sz1 > 0) {
                    int id = end1[--sz1];
                    nxt[tail[id]] = i;
                    tail[id] = i;
                    len[id]++;
                    end0[sz0++] = id;
                } else {
                    int id = numSeq++;
                    head[id] = i;
                    tail[id] = i;
                    len[id] = 1;
                    end0[sz0++] = id;
                }
            } else {
                if (sz0 == 0) {
                    return "-1\n";
                }
                int id = end0[--sz0];
                nxt[tail[id]] = i;
                tail[id] = i;
                len[id]++;
                end1[sz1++] = id;
            }
        }

        if (sz1 > 0) {
            return "-1\n";
        }

        StringBuilder sb = new StringBuilder(n * 8);
        sb.append(numSeq).append('\n');
        for (int id = 0; id < numSeq; id++) {
            sb.append(len[id]);
            int cur = head[id];
            while (cur != 0) {
                sb.append(' ').append(cur);
                cur = nxt[cur];
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    static String genValid(Random rng, int n, int maxExtraOnesBias) {
        char[] arr = new char[n];
        int c0 = 0;
        int c1 = 0;
        for (int i = 0; i < n; i++) {
            int rem = n - i;
            if (c0 == 0) {
                arr[i] = '0';
                c0++;
            } else if (c1 == rem) {
                arr[i] = '0';
                c1--;
                c0++;
            } else if (c1 + 1 > rem - 1) {
                arr[i] = '0';
                c1--;
                c0++;
            } else {
                int roll = rng.nextInt(100);
                if (roll < maxExtraOnesBias) {
                    arr[i] = '1';
                    c0--;
                    c1++;
                } else {
                    arr[i] = '0';
                    if (c1 > 0) {
                        c1--;
                    }
                    c0++;
                }
            }
        }
        if (c1 != 0) {
            // Repair only impossible tail if any (defensive; shouldn't trigger)
            return new String(arr);
        }
        return new String(arr);
    }

    static String genRandom(Random rng, int n, int pZeroPct) {
        char[] arr = new char[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (rng.nextInt(100) < pZeroPct) ? '0' : '1';
        }
        return new String(arr);
    }

    static String repeat(String pat, int targetLen) {
        StringBuilder sb = new StringBuilder(targetLen);
        while (sb.length() < targetLen) {
            int take = Math.min(pat.length(), targetLen - sb.length());
            sb.append(pat, 0, take);
        }
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        Path outRoot = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inDir = outRoot.resolve("Input");
        Path outDir = outRoot.resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(SEED);

        String[] edges = {
            "0010100",
            "111",
            "0",
            "1",
            "01",
            "10",
            "010",
            "01010",
            "000111",
            "010010",
            "00000",
            "001100",
            "0110",
            "00101100",
            "00110",
            "01010101010",
            "0001001010",
            "001010110",
            "00001110000",
            "0100100100101"
        };

        for (int tc = 0; tc < NUM_CASES; tc++) {
            String s;
            if (tc < 20) {
                s = edges[tc];
            } else if (tc < 70) {
                int idx = tc - 20;
                int n = 10 + rng.nextInt(49991);
                if (idx % 5 == 0) {
                    s = genValid(rng, n, 45);
                } else if (idx % 5 == 1) {
                    s = genValid(rng, n, 25);
                } else if (idx % 5 == 2) {
                    s = genValid(rng, n, 70);
                } else if (idx % 5 == 3) {
                    s = genRandom(rng, n, 50 + rng.nextInt(25));
                } else {
                    s = genRandom(rng, n, 40 + rng.nextInt(15));
                }
            } else {
                int maxN = 200000;
                switch (tc) {
                    case 70: s = repeat("0", maxN); break;
                    case 71: s = repeat("0", 199999); break;
                    case 72: s = repeat("0", 150000); break;
                    case 73: s = repeat("0", 199998) + "1"; break;
                    case 74: s = repeat("1", maxN); break;
                    case 75: s = "0" + repeat("1", maxN - 1); break;
                    case 76: s = repeat("01", 99999) + "0"; break;
                    case 77: s = repeat("01", 75000) + "0"; break;
                    case 78: s = repeat("01", 99998) + "0010"; break;
                    case 79: s = "0" + repeat("01", 99999) + "0"; break;
                    case 80: s = repeat("01", 100000); break;
                    case 81: s = repeat("10", 100000); break;
                    case 82: s = repeat("0", 100000) + repeat("1", 100000); break;
                    case 83: s = repeat("0", 100001) + repeat("1", 99999); break;
                    case 84: s = repeat("0", 66666) + repeat("1", 66666) + repeat("0", 66666); break;
                    case 85: s = repeat("0", 100000) + repeat("1", 50000) + repeat("0", 50000); break;
                    case 86: s = repeat("010", 66666) + "00"; break;
                    case 87: s = repeat("0100", 50000); break;
                    case 88: s = repeat("001010", 33333) + "00"; break;
                    case 89: s = repeat("01010", 40000); break;
                    case 90: s = repeat("0", 50000) + repeat("1", 50000) + repeat("0", 50000) + repeat("1", 49999) + "0"; break;
                    case 91: s = repeat("0", 50000) + repeat("1", 50000) + repeat("0", 50000) + repeat("1", 50000); break;
                    case 92: {
                        char[] arr = genValid(rng, maxN, 50).toCharArray();
                        arr[maxN - 2] = '1';
                        arr[maxN - 1] = '1';
                        s = new String(arr);
                        break;
                    }
                    case 93: s = genValid(rng, maxN, 50); break;
                    case 94: s = genValid(rng, maxN, 30); break;
                    case 95: s = genValid(rng, maxN, 75); break;
                    case 96: s = genValid(rng, 199999, 60); break;
                    case 97: s = genRandom(rng, maxN, 55); break;
                    case 98: s = genRandom(rng, maxN, 50); break;
                    default: s = genRandom(rng, maxN, 65); break;
                }
            }

            if (s.length() < 1 || s.length() > 200000) {
                throw new IllegalStateException("Invalid length at tc " + tc + ": " + s.length());
            }

            String out = solve(s);
            String name = String.format("%02d.txt", tc);
            try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                bw.write(s);
                bw.write('\n');
            }
            try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                bw.write(out);
            }
        }
        System.out.println("Generated " + NUM_CASES + " testcases in " + outRoot.toAbsolutePath());
    }
}
