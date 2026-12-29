import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Random;

public class gen {
    private static final long SEED = 494001L;

    private static String solve(String s) {
        int n = s.length();
        int open = 0;
        int close = 0;
        int hashes = 0;
        int lastHash = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                open++;
            } else if (ch == ')') {
                close++;
            } else {
                hashes++;
                lastHash = i;
            }
        }

        int lastVal = open - close - (hashes - 1);
        if (hashes == 0 || lastVal < 1) {
            return "-1\n";
        }

        int bal = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                bal++;
            } else if (ch == ')') {
                bal--;
            } else if (i == lastHash) {
                bal -= lastVal;
            } else {
                bal--;
            }
            if (bal < 0) {
                return "-1\n";
            }
        }

        if (bal != 0) {
            return "-1\n";
        }

        StringBuilder sb = new StringBuilder(hashes * 4);
        for (int i = 0; i < hashes - 1; i++) {
            sb.append("1\n");
        }
        sb.append(lastVal).append('\n');
        return sb.toString();
    }

    private static String repeat(String part, int times) {
        StringBuilder sb = new StringBuilder(part.length() * times);
        for (int i = 0; i < times; i++) {
            sb.append(part);
        }
        return sb.toString();
    }

    private static String makeValidRandom(Random rng, int targetLen, int hashCount) {
        int totalPairs = targetLen / 2;
        int openLeft = totalPairs;
        int closeLeft = totalPairs;
        int bal = 0;
        char[] raw = new char[totalPairs * 2];
        int[] closePositions = new int[totalPairs];
        int closeIdx = 0;

        for (int i = 0; i < raw.length; i++) {
            if (openLeft == 0) {
                raw[i] = ')';
                closeLeft--;
                bal--;
                closePositions[closeIdx++] = i;
            } else if (bal == 0) {
                raw[i] = '(';
                openLeft--;
                bal++;
            } else if (rng.nextBoolean()) {
                raw[i] = '(';
                openLeft--;
                bal++;
            } else {
                raw[i] = ')';
                closeLeft--;
                bal--;
                closePositions[closeIdx++] = i;
            }
        }

        int useHashes = Math.max(1, Math.min(hashCount, totalPairs));
        boolean[] isHash = new boolean[raw.length];
        for (int i = 0; i < useHashes; i++) {
            int pos = closePositions[rng.nextInt(totalPairs)];
            isHash[pos] = true;
        }

        StringBuilder sb = new StringBuilder(raw.length);
        for (int i = 0; i < raw.length; i++) {
            sb.append(isHash[i] ? '#' : raw[i]);
        }
        return sb.toString();
    }

    private static String makeValidWithLastSurplus(Random rng, int len, int extraOpen) {
        // Ensure valid prefix with last '#' absorbing extraOpen + 1
        int pairs = Math.max(extraOpen + 1, len / 2);
        StringBuilder sb = new StringBuilder(pairs * 2);
        int opens = Math.min(extraOpen, pairs - 1);
        for (int i = 0; i < opens; i++) {
            sb.append('(');
        }
        int remaining = Math.max(1, (len - opens) / 2);
        for (int i = 0; i < remaining; i++) {
            if (i % 3 == 0 && rng.nextInt(4) == 0) {
                sb.append("()");
            } else {
                sb.append('(');
            }
        }
        int bal = 0;
        for (int i = 0; i < sb.length(); i++) {
            bal += (sb.charAt(i) == '(') ? 1 : -1;
        }
        int hashBudget = Math.max(1, Math.min(bal, Math.max(1, len - sb.length())));
        int hashesBefore = Math.min(hashBudget - 1, Math.max(0, rng.nextInt(Math.max(1, bal / 2 + 1))));
        for (int i = 0; i < hashesBefore; i++) {
            sb.append('#');
            bal--;
        }
        int closeBefore = rng.nextInt(Math.max(1, Math.min(bal, len - sb.length())));
        for (int i = 0; i < closeBefore && sb.length() < len - 1; i++) {
            if (bal > 1) {
                sb.append(')');
                bal--;
            }
        }
        sb.append('#');
        if (sb.length() > 100000) {
            return makeValidRandom(rng, 100000, 1 + rng.nextInt(500));
        }
        return sb.toString();
    }

    private static String makeRandomRaw(Random rng, int len) {
        char[] chars = new char[len];
        for (int i = 0; i < len; i++) {
            int r = rng.nextInt(10);
            if (r < 5) {
                chars[i] = '(';
            } else if (r < 9) {
                chars[i] = ')';
            } else {
                chars[i] = '#';
            }
        }
        if (new String(chars).indexOf('#') == -1) {
            chars[rng.nextInt(len)] = '#';
        }
        return new String(chars);
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inputDir = baseDir.resolve("Input");
        Path outputDir = baseDir.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        String[] edgeCases = new String[] {
            "(((#)((#",
            "()((#((#(#()",
            "#",
            "(#)",
            "#((#)",
            "(((#)",
            "((#))(",
            "((#)#",
            "(((#)(#)",
            "(((#)))#",
            "(#",
            "#)",
            "(((#((#))",
            "(((((#(#(#(#()",
            "(((#)(#)(#)",
            "((#)(#))",
            "((((#",
            "((#(#",
            "()(#)",
            "((#)))#((("
        };

        for (int tc = 0; tc < 100; tc++) {
            String s;
            if (tc < 20) {
                s = edgeCases[tc];
            } else if (tc < 70) {
                int mode = (tc - 20) % 5;
                int len = 10 + rng.nextInt(4991);
                if (len % 2 == 1) {
                    len++;
                }
                if (mode == 0) {
                    s = makeValidRandom(rng, len, 1 + rng.nextInt(Math.max(1, len / 4)));
                } else if (mode == 1) {
                    s = makeValidWithLastSurplus(rng, len, 1 + rng.nextInt(Math.max(1, len / 5)));
                } else if (mode == 2) {
                    // Valid string with trailing '(' to trigger late negative dip
                    String base = makeValidRandom(rng, len - 2, 1 + rng.nextInt(10));
                    int lastH = base.lastIndexOf('#');
                    if (lastH >= 0) {
                        s = base.substring(0, lastH) + base.substring(lastH, base.length()) + ")(";
                    } else {
                        s = base + ")(";
                    }
                    if (s.length() > 100000) {
                        s = s.substring(0, 100000);
                    }
                } else if (mode == 3) {
                    s = makeRandomRaw(rng, Math.min(len, 200));
                } else {
                    // Mid-prefix negative dip right after a valid start
                    int k = 5 + rng.nextInt(500);
                    s = repeat("(", k) + "#" + repeat(")", k + 1) + repeat("(", k) + "#";
                }
            } else {
                int idx = tc - 70;
                if (idx == 0) {
                    s = repeat("(", 50000) + repeat("#", 50000);
                } else if (idx == 1) {
                    s = repeat("(", 99999) + "#";
                } else if (idx == 2) {
                    s = repeat("(", 50001) + repeat("#", 49999);
                } else if (idx == 3) {
                    s = repeat("(", 49999) + repeat("#", 50001);
                } else if (idx == 4) {
                    s = repeat("(", 50000) + "#" + repeat(")", 49999);
                } else if (idx == 5) {
                    s = repeat("(", 50000) + "#" + repeat(")", 49998) + "(";
                } else if (idx == 6) {
                    s = repeat("(", 49999) + "#" + repeat(")", 49999) + "#";
                } else if (idx == 7) {
                    s = repeat("()", 25000) + repeat("(", 25000) + repeat("#", 25000);
                } else if (idx == 8) {
                    s = repeat("#", 100000);
                } else if (idx == 9) {
                    s = repeat("(", 33333) + repeat("#", 33333) + repeat(")", 33333);
                } else if (idx == 10) {
                    s = repeat("(", 49999) + ")" + repeat("#", 49998) + "(" + "#";
                } else if (idx == 11) {
                    s = repeat("(", 50000) + repeat("#", 25000) + repeat(")", 25000);
                } else if (idx == 12) {
                    // Dip at very last char
                    s = repeat("(", 50000) + repeat(")", 49999) + "#";
                } else if (idx == 13) {
                    // Single hash at start
                    s = "#" + repeat("(", 99999);
                } else if (idx == 14) {
                    // Valid with alternating "(#"
                    s = repeat("(#", 50000);
                } else if (idx == 15) {
                    // Valid with alternating "((#" then many ")"
                    s = repeat("((#", 25000) + repeat(")", 25000);
                } else if (idx == 16) {
                    // Valid huge with last '#' absorbing 49999
                    s = repeat("(", 50000) + "#" + repeat("(", 24999) + repeat(")", 24999) + "#";
                } else if (idx == 17) {
                    // Invalid huge: extra close near end
                    s = repeat("(", 40000) + "#" + repeat(")", 40000) + repeat("(", 19999);
                } else if (idx == 18) {
                    // Valid: 100000 exact random
                    s = makeValidRandom(rng, 100000, 1);
                } else if (idx == 19) {
                    s = makeValidRandom(rng, 100000, 2);
                } else if (idx == 20) {
                    s = makeValidRandom(rng, 100000, 50);
                } else if (idx == 21) {
                    s = makeValidRandom(rng, 100000, 500);
                } else if (idx == 22) {
                    s = makeValidRandom(rng, 100000, 10000);
                } else if (idx == 23) {
                    s = makeValidRandom(rng, 100000, 49999);
                } else if (idx == 24) {
                    // Valid base turned invalid by swapping '(' and ')' near the end
                    String base = makeValidRandom(rng, 100000, 1000);
                    s = base.substring(0, 99996) + ")(#(";
                } else if (idx == 25) {
                    // Almost valid, negative dip at position 50000
                    s = repeat("(", 25000) + repeat(")", 25000) + "#" + repeat("(", 49999);
                } else if (idx == 26) {
                    // Valid with nested pairs then hashes then pairs
                    s = repeat("(", 30000) + repeat("()", 10000) + repeat("#", 20000) + repeat("(", 10000) + repeat(")", 20000);
                } else if (idx == 27) {
                    s = repeat("(", 99998) + "##";
                } else if (idx == 28) {
                    // Huge valid with first hash at 1 and last hash at 99999
                    s = "(" + "#" + repeat("(", 49998) + repeat(")", 49997) + "#)";
                } else {
                    s = makeRandomRaw(rng, 100000);
                }
            }

            String name = String.format(Locale.US, "%02d.txt", tc);
            String ans = solve(s);

            try (BufferedWriter iw = Files.newBufferedWriter(inputDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                iw.write(s);
                iw.write('\n');
            }
            try (BufferedWriter ow = Files.newBufferedWriter(outputDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                ow.write(ans);
            }
        }
    }
}
