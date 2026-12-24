import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class gen {

    private static final int MAX_LEN = 3_000_000;

    public static int solveTwoPass(String s) {
        int n = s.length();
        int maxLen = 0;

        int left = 0, right = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') left++;
            else right++;

            if (left == right) {
                maxLen = Math.max(maxLen, 2 * right);
            } else if (right > left) {
                left = 0;
                right = 0;
            }
        }

        left = 0;
        right = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') left++;
            else right++;

            if (left == right) {
                maxLen = Math.max(maxLen, 2 * left);
            } else if (left > right) {
                left = 0;
                right = 0;
            }
        }
        return maxLen;
    }

    public static int solveStack(String s) {
        int n = s.length();
        int[] stack = new int[n + 1];
        int top = 0;
        stack[top++] = -1;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                stack[top++] = i;
            } else {
                top--;
                if (top == 0) {
                    stack[top++] = i;
                } else {
                    maxLen = Math.max(maxLen, i - stack[top - 1]);
                }
            }
        }
        return maxLen;
    }

    private static void validate(int idx, String s) {
        if (s == null || s.length() < 1 || s.length() > MAX_LEN) {
            throw new IllegalStateException("Invalid length at case " + idx + ": " + (s == null ? -1 : s.length()));
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != '(' && c != ')') {
                throw new IllegalStateException("Invalid char at case " + idx + ": " + c);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, String s) throws IOException {
        validate(idx, s);

        int ans1 = solveTwoPass(s);
        int ans2 = solveStack(s);
        if (ans1 != ans2) {
            throw new IllegalStateException("Solver mismatch at case " + idx + ": twoPass=" + ans1 + ", stack=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        File inFile = new File(inDir, "input" + idxStr + ".txt");
        File outFile = new File(outDir, "output" + idxStr + ".txt");

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new BufferedOutputStream(new FileOutputStream(inFile), 1 << 16), StandardCharsets.UTF_8),
                1 << 16)) {
            bw.write(s);
            bw.newLine();
        }

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new BufferedOutputStream(new FileOutputStream(outFile)), StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans1));
            bw.newLine();
        }
    }

    private static String randomParens(Random rand, int len, double openProb) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(rand.nextDouble() < openProb ? '(' : ')');
        }
        return sb.toString();
    }

    private static String repeatStr(char c, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) sb.append(c);
        return sb.toString();
    }

    private static String alternatingPairs(int len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append((i & 1) == 0 ? '(' : ')');
        }
        return sb.toString();
    }

    private static String nestedPairs(int len) {
        int pairs = len / 2;
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < pairs; i++) sb.append('(');
        for (int i = 0; i < pairs; i++) sb.append(')');
        if ((len & 1) == 1) sb.append('(');
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Longest Well-Formed Stretch/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121803L);
        int idx = 0;

        // 00 - 02: Official Snapshot Sample Cases
        emit(inDir, outDir, idx++, "(()");
        emit(inDir, outDir, idx++, ")()())");
        emit(inDir, outDir, idx++, "))((");

        // 03 - 15: Small Edge & Corner Cases
        emit(inDir, outDir, idx++, "(");
        emit(inDir, outDir, idx++, ")");
        emit(inDir, outDir, idx++, "()");
        emit(inDir, outDir, idx++, ")(");
        emit(inDir, outDir, idx++, "((");
        emit(inDir, outDir, idx++, "))");
        emit(inDir, outDir, idx++, "()(()");
        emit(inDir, outDir, idx++, "()(())");
        emit(inDir, outDir, idx++, "((()))");
        emit(inDir, outDir, idx++, "(()())");
        emit(inDir, outDir, idx++, ")((((");
        emit(inDir, outDir, idx++, "()()()");
        emit(inDir, outDir, idx++, "(()(((()");

        // 16 - 39: Small-to-Medium Cases (10 to 5,000)
        int[] medLens = {
            10, 15, 25, 40, 64, 100, 150, 250,
            400, 500, 750, 1000, 1250, 1500, 1800, 2000,
            2500, 3000, 3500, 4000, 4321, 4500, 4999, 5000
        };
        for (int i = 0; i < medLens.length; i++) {
            int len = medLens[i];
            int mode = i % 6;
            if (mode == 0) {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.50));
            } else if (mode == 1) {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.72));
            } else if (mode == 2) {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.28));
            } else if (mode == 3) {
                emit(inDir, outDir, idx++, nestedPairs(len));
            } else if (mode == 4) {
                StringBuilder sb = new StringBuilder(alternatingPairs(len));
                sb.setCharAt(len / 3, ')');
                sb.setCharAt((2 * len) / 3, '(');
                emit(inDir, outDir, idx++, sb.toString());
            } else {
                // Planted valid blocks separated by invalid markers
                StringBuilder sb = new StringBuilder(len);
                while (sb.length() < len) {
                    int rem = len - sb.length();
                    if (rem >= 20) {
                        sb.append(nestedPairs(10));
                        sb.append((rand.nextBoolean()) ? "(" : "))");
                    } else {
                        sb.append(rand.nextBoolean() ? '(' : ')');
                    }
                }
                emit(inDir, outDir, idx++, sb.substring(0, len));
            }
        }

        // 40 - 69: Medium-to-Large Cases (10,000 to 500,000)
        int[] largeLens = {
            10000, 15000, 20000, 30000, 40000, 50000, 65000, 80000, 95000, 100000,
            120000, 140000, 160000, 180000, 200000, 220000, 240000, 260000, 280000, 300000,
            320000, 340000, 360000, 380000, 400000, 420000, 450000, 475000, 499999, 500000
        };
        for (int i = 0; i < largeLens.length; i++) {
            int len = largeLens[i];
            int mode = i % 5;
            if (mode == 0) {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.50));
            } else if (mode == 1) {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.60));
            } else if (mode == 2) {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.40));
            } else if (mode == 3) {
                // Prefix excess '(' followed by long valid stretch
                StringBuilder sb = new StringBuilder(len);
                int excess = 50;
                for (int k = 0; k < excess; k++) sb.append('(');
                sb.append(alternatingPairs(len - excess));
                emit(inDir, outDir, idx++, sb.toString());
            } else {
                // Long valid stretch interrupted at 60% by unmatched ')'
                StringBuilder sb = new StringBuilder(alternatingPairs(len));
                sb.setCharAt((len * 3) / 5, ')');
                emit(inDir, outDir, idx++, sb.toString());
            }
        }

        // 70 - 89: Very Large Cases (600,000 to 2,500,000)
        int[] vLargeLens = {
            600000, 700000, 800000, 900000, 1000000,
            1100000, 1200000, 1300000, 1400000, 1500000,
            1600000, 1700000, 1800000, 1900000, 2000000,
            2100000, 2200000, 2300000, 2400000, 2500000
        };
        for (int i = 0; i < vLargeLens.length; i++) {
            int len = vLargeLens[i];
            int mode = i % 4;
            if (mode == 0) {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.50));
            } else if (mode == 1) {
                emit(inDir, outDir, idx++, nestedPairs(len));
            } else if (mode == 2) {
                StringBuilder sb = new StringBuilder(len);
                sb.append(nestedPairs(len / 3));
                sb.append(")");
                sb.append(alternatingPairs(len - (len / 3) - 1));
                emit(inDir, outDir, idx++, sb.toString());
            } else {
                emit(inDir, outDir, idx++, randomParens(rand, len, 0.55));
            }
        }

        // 90 - 99: Max Constraint Stress Cases (up to 3,000,000)
        // 90: 3M all '('
        emit(inDir, outDir, idx++, repeatStr('(', MAX_LEN));
        // 91: 3M all ')'
        emit(inDir, outDir, idx++, repeatStr(')', MAX_LEN));
        // 92: 1.5M '(' + 1.5M ')' (deepest possible valid nesting)
        emit(inDir, outDir, idx++, nestedPairs(MAX_LEN));
        // 93: 3M alternating '()()...'
        emit(inDir, outDir, idx++, alternatingPairs(MAX_LEN));
        // 94: 3M alternating broken in middle by ')'
        {
            StringBuilder sb = new StringBuilder(alternatingPairs(MAX_LEN));
            sb.setCharAt(MAX_LEN / 2, ')');
            emit(inDir, outDir, idx++, sb.toString());
        }
        // 95: 3M random 50/50
        emit(inDir, outDir, idx++, randomParens(rand, MAX_LEN, 0.50));
        // 96: 3M '(' followed by nested valid half
        emit(inDir, outDir, idx++, repeatStr('(', 1_000_000) + nestedPairs(2_000_000));
        // 97: 2M nested valid followed by ')'s
        emit(inDir, outDir, idx++, nestedPairs(2_000_000) + repeatStr(')', 1_000_000));
        // 98: 2,999,999 odd max length with 1 leading '(' + 1,499,999 nested pairs
        emit(inDir, outDir, idx++, "(" + nestedPairs(MAX_LEN - 2));
        // 99: 1.5M ')' + 1.5M '(' -> 0
        emit(inDir, outDir, idx++, repeatStr(')', MAX_LEN / 2) + repeatStr('(', MAX_LEN / 2));

        if (idx != 100) {
            throw new IllegalStateException("Expected 100 test cases, generated " + idx);
        }

        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
