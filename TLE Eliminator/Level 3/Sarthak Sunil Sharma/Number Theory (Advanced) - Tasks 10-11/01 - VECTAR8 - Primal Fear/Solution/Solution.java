import java.io.*;
import java.util.*;

public class Solution {
    static final int LIMIT = 999999;
    static final int[] SPECIAL_PRIMES = buildSpecialPrimes();

    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        for (int d = 3; d * d <= n; d += 2) {
            if (n % d == 0) return false;
        }
        return true;
    }

    static int[] buildSpecialPrimes() {
        List<Integer> values = new ArrayList<>();
        Collections.addAll(values, 2, 3, 5, 7);

        // Extend an already valid suffix by prepending a nonzero digit.
        for (int i = 0; i < values.size(); i++) {
            int suffix = values.get(i);
            int power = 10;
            while (power <= suffix) power *= 10;

            for (int digit = 1; digit <= 9; digit++) {
                int candidate = digit * power + suffix;
                if (candidate > LIMIT) break;

                if (isPrime(candidate)) {
                    values.add(candidate);
                }
            }
        }

        Collections.sort(values);
        int[] result = new int[values.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = values.get(i);
        }
        return result;
    }

    static int countUpTo(int n) {
        // Upper bound: first index with a value strictly greater than n.
        int left = 0, right = SPECIAL_PRIMES.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (SPECIAL_PRIMES[mid] <= n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        int t = fs.nextInt();
        StringBuilder answer = new StringBuilder();

        for (int i = 0; i < t; i++) {
            answer.append(countUpTo(fs.nextInt())).append('\n');
        }

        System.out.print(answer);
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing integer");
            } while (c <= ' ');

            int x = 0;
            while (c >= '0' && c <= '9') {
                x = x * 10 + c - '0';
                c = read();
            }
            return x;
        }
    }
}
