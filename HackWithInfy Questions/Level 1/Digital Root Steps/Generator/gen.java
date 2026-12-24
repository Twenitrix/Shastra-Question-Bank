import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class gen {
    private static final int TOTAL_TESTS = 100;
    private static final int MAX_EXP = 100000;

    public static void main(String[] args) throws IOException {
        File baseDir = resolveTestcasesDir();
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        if (!inputDir.exists() && !inputDir.mkdirs()) {
            throw new IOException("Failed to create input directory: " + inputDir);
        }
        if (!outputDir.exists() && !outputDir.mkdirs()) {
            throw new IOException("Failed to create output directory: " + outputDir);
        }

        Random rng = new Random(20260601L);

        for (int tc = 0; tc < TOTAL_TESTS; tc++) {
            String nStr = buildTestCase(tc, rng);
            int ans = solve(nStr);

            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            try (PrintWriter inOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile)))) {
                inOut.println(nStr);
            }
            try (PrintWriter outOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile)))) {
                outOut.println(ans);
            }
        }
        System.out.println("Generated " + TOTAL_TESTS + " testcases for Digital Root Steps.");
    }

    private static File resolveTestcasesDir() {
        File cwd = new File(".").getAbsoluteFile();
        if ("Generator".equals(cwd.getName()) || new File("gen.java").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static int solve(String nStr) {
        if (nStr.length() <= 1) {
            return 0;
        }
        long sum = 0;
        for (int i = 0; i < nStr.length(); i++) {
            sum += nStr.charAt(i) - '0';
        }
        int steps = 1;
        while (sum >= 10) {
            long next = 0;
            long tmp = sum;
            while (tmp > 0) {
                next += tmp % 10;
                tmp /= 10;
            }
            sum = next;
            steps++;
        }
        return steps;
    }

    private static String buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF sample cases
        if (tc == 0) return "987";
        if (tc == 1) return "5";
        if (tc == 2) return "99999999999";

        // 03..19: Edge / Base cases
        switch (tc) {
            case 3: return "0";
            case 4: return "1";
            case 5: return "9";
            case 6: return "10";
            case 7: return "11";
            case 8: return "18";
            case 9: return "19";
            case 10: return "29";
            case 11: return "99";
            case 12: return "100";
            case 13: return "199";
            case 14: return "999";
            case 15: return "199999";
            case 16: return "299999";
            case 17: return "899999";
            case 18: return "999999";
            case 19: return "1000000000000000000";
            default: break;
        }

        // 20..69: Mid-range random stress cases (lengths 2..50000)
        if (tc < 70) {
            if (tc % 7 == 0) {
                int targetSum = 199 + (tc * 100);
                return buildNumberWithDigitSum(targetSum, Math.min(50000, targetSum + 500), rng);
            }
            if (tc % 7 == 1) {
                int[] fourStepSums = {19999, 29999, 39999, 49999, 59999, 69999, 79999};
                int target = fourStepSums[tc % fourStepSums.length];
                return buildNumberWithDigitSum(target, 25000, rng);
            }
            int len = 2 + rng.nextInt(49998);
            if (tc < 30) {
                len = 2 + rng.nextInt(100);
            } else if (tc < 45) {
                len = 100 + rng.nextInt(5000);
            }
            return randomDigits(len, rng);
        }

        // 70..99: Pathological & max-constraint boundary cases
        if (tc == 70) {
            // Exact max: 10^100000 -> "1" followed by 100000 zeros
            return repeatChar('1', 1) + repeatChar('0', MAX_EXP);
        }
        if (tc == 71) {
            // 10^100000 - 1 -> 100000 nines
            return repeatChar('9', MAX_EXP);
        }
        if (tc == 72) {
            // 100000 ones -> sum = 100000 -> 1 (2 steps)
            return repeatChar('1', MAX_EXP);
        }
        if (tc == 73) {
            // 100000 digits with sum = 199999 -> 46 -> 10 -> 1 (4 steps!)
            return buildNumberWithDigitSum(199999, MAX_EXP, rng);
        }
        if (tc == 74) {
            // 100000 digits with sum = 299999 -> 47 -> 11 -> 2 (4 steps!)
            return buildNumberWithDigitSum(299999, MAX_EXP, rng);
        }
        if (tc == 75) {
            // 100000 digits with sum = 399999 -> 48 -> 12 -> 3 (4 steps!)
            return buildNumberWithDigitSum(399999, MAX_EXP, rng);
        }
        if (tc == 76) {
            // 100000 digits with sum = 499999 -> 49 -> 13 -> 4 (4 steps!)
            return buildNumberWithDigitSum(499999, MAX_EXP, rng);
        }
        if (tc == 77) {
            // 100000 digits with sum = 899999 -> 53 -> 8 (3 steps)
            return buildNumberWithDigitSum(899999, MAX_EXP, rng);
        }
        if (tc == 78) {
            // 100000 digits with sum = 99999 -> 45 -> 9 (3 steps)
            return buildNumberWithDigitSum(99999, MAX_EXP, rng);
        }
        if (tc == 79) {
            // 100000 digits with sum = 100009 -> 10 -> 1 (3 steps)
            return buildNumberWithDigitSum(100009, MAX_EXP, rng);
        }
        if (tc < 90) {
            int[] specialSums = {199999, 299999, 499999, 599999, 699999, 799999, 889999, 899999, 99999, 109999};
            return buildNumberWithDigitSum(specialSums[tc - 80], MAX_EXP, rng);
        }
        // 90..99: Full 100000-digit random stress cases
        return randomDigits(MAX_EXP, rng);
    }

    private static String repeatChar(char ch, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) {
            sb.append(ch);
        }
        return sb.toString();
    }

    private static String randomDigits(int len, Random rng) {
        StringBuilder sb = new StringBuilder(len);
        sb.append((char) ('1' + rng.nextInt(9)));
        for (int i = 1; i < len; i++) {
            sb.append((char) ('0' + rng.nextInt(10)));
        }
        return sb.toString();
    }

    private static String buildNumberWithDigitSum(int targetSum, int len, Random rng) {
        int[] digits = new int[len];
        digits[0] = 1;
        int rem = targetSum - 1;
        // Distribute remaining sum randomly
        for (int i = 0; i < len && rem > 0; i++) {
            int maxAdd = 9 - digits[i];
            if (maxAdd > 0 && rem > 0) {
                int add = Math.min(maxAdd, rem);
                digits[i] += add;
                rem -= add;
            }
        }
        // Shuffle positions 1..len-1 while keeping digits[0] >= 1
        for (int i = len - 1; i >= 1; i--) {
            int j = 1 + rng.nextInt(i);
            int tmp = digits[i];
            digits[i] = digits[j];
            digits[j] = tmp;
        }
        StringBuilder sb = new StringBuilder(len);
        for (int d : digits) {
            sb.append((char) ('0' + d));
        }
        return sb.toString();
    }
}
