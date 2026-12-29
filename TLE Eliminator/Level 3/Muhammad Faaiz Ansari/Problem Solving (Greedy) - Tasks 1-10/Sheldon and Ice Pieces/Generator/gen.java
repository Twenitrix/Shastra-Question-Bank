import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Random;

public class gen {
    private static final long SEED = 328002L;

    private static int normalize(char ch) {
        if (ch == '9') {
            return 6;
        }
        if (ch == '5') {
            return 2;
        }
        return ch - '0';
    }

    private static int solve(String t, String s) {
        int[] need = new int[10];
        for (int i = 0; i < t.length(); i++) {
            need[normalize(t.charAt(i))]++;
        }
        int[] avail = new int[10];
        for (int i = 0; i < s.length(); i++) {
            avail[normalize(s.charAt(i))]++;
        }
        int ans = Integer.MAX_VALUE;
        for (int d = 0; d < 10; d++) {
            if (need[d] > 0) {
                ans = Math.min(ans, avail[d] / need[d]);
            }
        }
        return ans;
    }

    private static String randomDigits(Random rng, int len, char[] alphabet) {
        char[] buf = new char[len];
        for (int i = 0; i < len; i++) {
            buf[i] = alphabet[rng.nextInt(alphabet.length)];
        }
        return new String(buf);
    }

    private static String repeatChar(char c, int count) {
        char[] buf = new char[count];
        for (int i = 0; i < count; i++) {
            buf[i] = c;
        }
        return new String(buf);
    }

    private static String shuffle(Random rng, String s) {
        char[] arr = s.toCharArray();
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return new String(arr);
    }

    private static String buildExactCopies(Random rng, String t, int copies, int extra, char[] allDigits) {
        StringBuilder sb = new StringBuilder();
        for (int c = 0; c < copies; c++) {
            for (int i = 0; i < t.length(); i++) {
                char ch = t.charAt(i);
                if ((ch == '2' || ch == '5') && rng.nextBoolean()) {
                    ch = (ch == '2') ? '5' : '2';
                } else if ((ch == '6' || ch == '9') && rng.nextBoolean()) {
                    ch = (ch == '6') ? '9' : '6';
                }
                sb.append(ch);
            }
        }
        for (int i = 0; i < extra && sb.length() < 200; i++) {
            sb.append(allDigits[rng.nextInt(allDigits.length)]);
        }
        return shuffle(rng, sb.toString());
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inputDir = baseDir.resolve("Input");
        Path outputDir = baseDir.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);
        char[] allDigits = "0123456789".toCharArray();
        char[] twoFive = "25".toCharArray();
        char[] sixNine = "69".toCharArray();
        char[] equivDigits = "2569".toCharArray();

        String[][] edgeCases = new String[][] {
            {"42", "2345"},
            {"42", "24569"},
            {"1", "0"},
            {"2", "5"},
            {"6", "9"},
            {"25", "2255"},
            {"69", "696969"},
            {"169", "1196961"},
            {"2525", "25252525"},
            {"9999", "666666666666"},
            {"1", "1"},
            {"10000", "10000"},
            {"10000", "1000"},
            {"1234", "123567890"},
            {"9876", "687998766876"},
            {"5269", "259625962596"},
            {"7777", "777"},
            {"1111", "1111111111111"},
            {"42", "2222225555554"},
            {"9060", "006900960066"}
        };

        for (int tc = 0; tc < 100; tc++) {
            String t;
            String s;

            if (tc < 20) {
                t = edgeCases[tc][0];
                s = edgeCases[tc][1];
            } else if (tc < 70) {
                int mode = (tc - 20) % 5;
                if (mode == 0) {
                    int tv = 1 + rng.nextInt(10000);
                    t = Integer.toString(tv);
                    int sLen = 1 + rng.nextInt(200);
                    s = randomDigits(rng, sLen, allDigits);
                } else if (mode == 1) {
                    int tLen = 1 + rng.nextInt(4);
                    t = randomDigits(rng, tLen, twoFive);
                    int sLen = 1 + rng.nextInt(150);
                    s = randomDigits(rng, sLen, twoFive);
                } else if (mode == 2) {
                    int tLen = 1 + rng.nextInt(4);
                    t = randomDigits(rng, tLen, sixNine);
                    int sLen = 1 + rng.nextInt(150);
                    s = randomDigits(rng, sLen, sixNine);
                } else if (mode == 3) {
                    int tv = 1 + rng.nextInt(10000);
                    t = Integer.toString(tv);
                    int maxCopies = Math.max(1, 180 / t.length());
                    int copies = 1 + rng.nextInt(maxCopies);
                    int extra = rng.nextInt(Math.max(1, 200 - copies * t.length() + 1));
                    s = buildExactCopies(rng, t, copies, extra, allDigits);
                } else {
                    int tLen = 1 + rng.nextInt(4);
                    t = randomDigits(rng, tLen, equivDigits);
                    int sLen = 1 + rng.nextInt(180);
                    s = randomDigits(rng, sLen, equivDigits);
                }
            } else {
                int idx = tc - 70;
                if (idx == 0) {
                    t = "10000";
                    s = shuffle(rng, repeatChar('1', 40) + repeatChar('0', 160));
                } else if (idx == 1) {
                    t = "10000";
                    s = shuffle(rng, repeatChar('1', 39) + repeatChar('0', 161));
                } else if (idx == 2) {
                    t = "10000";
                    s = shuffle(rng, repeatChar('1', 41) + repeatChar('0', 159));
                } else if (idx == 3) {
                    t = "9999";
                    s = randomDigits(rng, 200, sixNine);
                } else if (idx == 4) {
                    t = "2222";
                    s = randomDigits(rng, 200, twoFive);
                } else if (idx == 5) {
                    t = "1";
                    s = repeatChar('1', 200);
                } else if (idx == 6) {
                    t = "1";
                    s = repeatChar('0', 200);
                } else if (idx == 7) {
                    t = "2569";
                    s = randomDigits(rng, 200, equivDigits);
                } else if (idx == 8) {
                    t = "5296";
                    s = shuffle(rng, repeatChar('2', 50) + repeatChar('5', 50) + repeatChar('6', 49) + repeatChar('9', 51));
                } else if (idx == 9) {
                    t = "8888";
                    s = repeatChar('8', 200);
                } else if (idx == 10) {
                    t = "8888";
                    s = repeatChar('8', 199) + "7";
                } else if (idx == 11) {
                    t = "9876";
                    s = shuffle(rng, repeatChar('6', 50) + repeatChar('9', 50) + repeatChar('8', 50) + repeatChar('7', 50));
                } else if (idx == 12) {
                    t = "9876";
                    s = shuffle(rng, repeatChar('6', 50) + repeatChar('9', 50) + repeatChar('8', 51) + repeatChar('7', 49));
                } else if (idx == 13) {
                    t = "10000";
                    s = repeatChar('0', 200);
                } else if (idx == 14) {
                    t = "10000";
                    s = repeatChar('1', 200);
                } else if (idx == 15) {
                    t = "25";
                    s = randomDigits(rng, 200, twoFive);
                } else if (idx == 16) {
                    t = "69";
                    s = randomDigits(rng, 200, sixNine);
                } else if (idx == 17) {
                    t = "5";
                    s = repeatChar('2', 200);
                } else if (idx == 18) {
                    t = "9";
                    s = repeatChar('6', 200);
                } else if (idx == 19) {
                    t = "1234";
                    s = shuffle(rng, repeatChar('1', 50) + repeatChar('2', 25) + repeatChar('5', 25) + repeatChar('3', 50) + repeatChar('4', 50));
                } else if (idx < 25) {
                    int tv = 1000 + rng.nextInt(9001);
                    t = Integer.toString(tv);
                    int copies = 200 / t.length();
                    s = buildExactCopies(rng, t, copies, 200 - copies * t.length(), allDigits);
                } else {
                    int tv = 1 + rng.nextInt(10000);
                    t = Integer.toString(tv);
                    s = randomDigits(rng, 200, allDigits);
                    if (idx == 29) {
                        t = "9999";
                        s = repeatChar('6', 199) + "0";
                    }
                }
            }

            String name = String.format(Locale.US, "%02d.txt", tc);
            int ans = solve(t, s);

            try (BufferedWriter iw = Files.newBufferedWriter(inputDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                iw.write(t);
                iw.write('\n');
                iw.write(s);
                iw.write('\n');
            }
            try (BufferedWriter ow = Files.newBufferedWriter(outputDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                ow.write(Integer.toString(ans));
                ow.write('\n');
            }
        }
    }
}
