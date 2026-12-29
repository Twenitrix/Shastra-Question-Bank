import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final long SEED = 15401L;
    private static final int NUM_CASES = 100;

    static int solve(String s, String[] pairs) {
        int[] partner = new int[26];
        Arrays.fill(partner, -1);
        for (String pair : pairs) {
            int a = pair.charAt(0) - 'a';
            int b = pair.charAt(1) - 'a';
            partner[a] = b;
            partner[b] = a;
        }
        int n = s.length();
        int ans = 0;
        int i = 0;
        while (i < n) {
            int c1 = s.charAt(i) - 'a';
            if (partner[c1] == -1) {
                i++;
                continue;
            }
            int c2 = partner[c1];
            int cnt1 = 0;
            int cnt2 = 0;
            while (i < n) {
                int c = s.charAt(i) - 'a';
                if (c == c1) {
                    cnt1++;
                } else if (c == c2) {
                    cnt2++;
                } else {
                    break;
                }
                i++;
            }
            ans += Math.min(cnt1, cnt2);
        }
        return ans;
    }

    static String[] randomDisjointPairs(Random rng, int k) {
        char[] alpha = new char[26];
        for (int i = 0; i < 26; i++) {
            alpha[i] = (char) ('a' + i);
        }
        for (int i = 25; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            char tmp = alpha[i];
            alpha[i] = alpha[j];
            alpha[j] = tmp;
        }
        String[] pairs = new String[k];
        for (int i = 0; i < k; i++) {
            pairs[i] = "" + alpha[2 * i] + alpha[2 * i + 1];
        }
        return pairs;
    }

    static String repeat(String pat, int len) {
        StringBuilder sb = new StringBuilder(len);
        while (sb.length() < len) {
            int take = Math.min(pat.length(), len - sb.length());
            sb.append(pat, 0, take);
        }
        return sb.toString();
    }

    static String genRuns(Random rng, int n, String[] pairs, boolean allowFree) {
        char[] arr = new char[n];
        int idx = 0;
        while (idx < n) {
            if (pairs.length == 0 || (allowFree && rng.nextInt(5) == 0)) {
                arr[idx++] = (char) ('a' + rng.nextInt(26));
                continue;
            }
            String p = pairs[rng.nextInt(pairs.length)];
            int runLen = Math.min(n - idx, 1 + rng.nextInt(200));
            int bias = 20 + rng.nextInt(61);
            for (int j = 0; j < runLen; j++) {
                arr[idx++] = (rng.nextInt(100) < bias) ? p.charAt(0) : p.charAt(1);
            }
        }
        return new String(arr);
    }

    static String genRandom(Random rng, int n, int alphabetSize) {
        char[] arr = new char[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (char) ('a' + rng.nextInt(alphabetSize));
        }
        return new String(arr);
    }

    public static void main(String[] args) throws IOException {
        Path outRoot = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inDir = outRoot.resolve("Input");
        Path outDir = outRoot.resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(SEED);

        String[] all13 = {
            "ab", "cd", "ef", "gh", "ij", "kl", "mn", "op", "qr", "st", "uv", "wx", "yz"
        };

        String[] edgeS = {
            "ababa",
            "aaba",
            "abc",
            "a",
            "a",
            "ab",
            "ba",
            "abxba",
            "abxab",
            "aaabxbbba",
            "aaaaabbbbb",
            "aaaaabbb",
            "aabbccdd",
            "abcdef",
            "abcdefghijklmnopqrstuvwxyz",
            "zzzzz",
            "azazaz",
            "abcabcabc",
            "abccba",
            "aabbaaccddcc"
        };
        String[][] edgeP = {
            {"ab"},
            {"ab"},
            {},
            {},
            {"ab"},
            {"ab"},
            {"ab"},
            {"ab"},
            {"ab"},
            {"ab"},
            {"ab"},
            {"ab"},
            {"ab", "cd"},
            {"ab", "cd", "ef"},
            all13,
            all13,
            {"za"},
            {"ac"},
            {"ab", "cd"},
            {"ab", "cd"}
        };

        for (int tc = 0; tc < NUM_CASES; tc++) {
            String s;
            String[] pairs;
            if (tc < 20) {
                s = edgeS[tc];
                pairs = edgeP[tc];
            } else if (tc < 70) {
                int n = 10 + rng.nextInt(29991);
                int k = rng.nextInt(14);
                pairs = randomDisjointPairs(rng, k);
                int mode = tc % 5;
                if (mode == 0) {
                    s = genRuns(rng, n, pairs, false);
                } else if (mode == 1) {
                    s = genRuns(rng, n, pairs, true);
                } else if (mode == 2) {
                    s = genRandom(rng, n, 26);
                } else if (mode == 3 && k > 0) {
                    s = repeat(pairs[0], n);
                } else {
                    s = genRandom(rng, n, 2 + rng.nextInt(25));
                }
            } else {
                int maxN = 100000;
                switch (tc) {
                    case 70: pairs = new String[]{"ab"}; s = repeat("ab", maxN); break;
                    case 71: pairs = new String[]{"ab"}; s = repeat("ba", maxN); break;
                    case 72: pairs = new String[]{"ab"}; s = repeat("a", 50000) + repeat("b", 50000); break;
                    case 73: pairs = new String[]{"ab"}; s = repeat("a", 99999) + "b"; break;
                    case 74: pairs = new String[]{"ab"}; s = "b" + repeat("a", 99999); break;
                    case 75: pairs = new String[]{"ab"}; s = repeat("abx", maxN); break;
                    case 76: pairs = new String[]{"ab"}; s = repeat("aab", maxN); break;
                    case 77: pairs = new String[]{"ab"}; s = repeat("aabb", maxN); break;
                    case 78: pairs = new String[]{"ab"}; s = repeat("a", maxN); break;
                    case 79: pairs = new String[]{}; s = genRandom(rng, maxN, 26); break;
                    case 80: pairs = new String[]{}; s = repeat("ab", maxN); break;
                    case 81: pairs = all13; s = repeat("abcdefghijklmnopqrstuvwxyz", maxN); break;
                    case 82: pairs = all13; s = repeat("ab", maxN); break;
                    case 83: pairs = all13; s = repeat("aabbccddeeffgghhiijjkkllmmnnooppqqrrssttuuvvwwxxyyzz", maxN); break;
                    case 84: pairs = all13; s = repeat("acegikmoqsuwybdfhjlnprtvxz", maxN); break;
                    case 85: pairs = all13; s = genRuns(rng, maxN, all13, false); break;
                    case 86: pairs = all13; s = genRandom(rng, maxN, 26); break;
                    case 87: pairs = randomDisjointPairs(rng, 13); s = genRuns(rng, maxN, pairs, false); break;
                    case 88: pairs = randomDisjointPairs(rng, 13); s = genRandom(rng, maxN, 26); break;
                    case 89: pairs = randomDisjointPairs(rng, 12); s = genRuns(rng, maxN, pairs, true); break;
                    case 90: pairs = randomDisjointPairs(rng, 8); s = genRuns(rng, maxN, pairs, false); break;
                    case 91: pairs = randomDisjointPairs(rng, 5); s = genRuns(rng, maxN, pairs, true); break;
                    case 92: pairs = randomDisjointPairs(rng, 1); s = genRandom(rng, maxN, 26); break;
                    case 93: pairs = randomDisjointPairs(rng, 1); s = genRandom(rng, maxN, 3); break;
                    case 94: pairs = randomDisjointPairs(rng, 13); s = repeat(pairs[0] + pairs[1] + pairs[2], maxN); break;
                    case 95: pairs = randomDisjointPairs(rng, 13); s = repeat(pairs[0], 50000) + repeat(pairs[12], 50000); break;
                    case 96: pairs = randomDisjointPairs(rng, 10); s = genRuns(rng, maxN, pairs, false); break;
                    case 97: pairs = randomDisjointPairs(rng, 13); s = repeat("z", maxN); break;
                    case 98: pairs = randomDisjointPairs(rng, 13); s = genRuns(rng, maxN, pairs, false); break;
                    default: pairs = randomDisjointPairs(rng, 13); s = genRandom(rng, maxN, 26); break;
                }
            }

            int ans = solve(s, pairs);
            String name = String.format("%02d.txt", tc);

            try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                bw.write(s);
                bw.write('\n');
                bw.write(Integer.toString(pairs.length));
                bw.write('\n');
                for (String p : pairs) {
                    bw.write(p);
                    bw.write('\n');
                }
            }
            try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                bw.write(Integer.toString(ans));
                bw.write('\n');
            }
        }
        System.out.println("Generated " + NUM_CASES + " testcases in " + outRoot.toAbsolutePath());
    }
}
