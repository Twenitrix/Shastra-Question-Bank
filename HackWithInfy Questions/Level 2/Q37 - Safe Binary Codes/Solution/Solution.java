// Safe Binary Codes - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLong()) return;
        long n = scanner.nextLong();
        int k = scanner.nextInt();

        if (k == 1) {
            System.out.println(1);
            return;
        }

        long[][] mat = new long[k][k];
        for (int s = 0; s < k; s++) {
            mat[0][s] = 1; // append '0' resets trailing ones to 0
            if (s + 1 < k) {
                mat[s + 1][s] = 1; // append '1' increments trailing ones
            }
        }

        long[][] res = matPow(mat, n, k);
        long ans = 0;
        for (int s = 0; s < k; s++) {
            ans = (ans + res[s][0]) % MOD;
        }
        System.out.println(ans);
    }

    static long[][] matPow(long[][] base, long exp, int k) {
        long[][] res = new long[k][k];
        for (int i = 0; i < k; i++) res[i][i] = 1;
        while (exp > 0) {
            if ((exp & 1L) != 0) res = mul(res, base, k);
            base = mul(base, base, k);
            exp >>= 1;
        }
        return res;
    }

    static long[][] mul(long[][] a, long[][] b, int k) {
        long[][] c = new long[k][k];
        for (int i = 0; i < k; i++) {
            for (int mid = 0; mid < k; mid++) {
                long aik = a[i][mid];
                if (aik == 0) continue;
                for (int j = 0; j < k; j++) {
                    c[i][j] = (c[i][j] + aik * b[mid][j]) % MOD;
                }
            }
        }
        return c;
    }
}
