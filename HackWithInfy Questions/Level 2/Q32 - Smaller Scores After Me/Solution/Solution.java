// Smaller Scores After Me - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int[] a = new int[n];
        int[] sorted = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
            sorted[i] = a[i];
        }

        Arrays.sort(sorted);
        int unique = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[unique++] = sorted[i];
            }
        }

        int[] bit = new int[unique + 1];
        int[] ans = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            int rank = Arrays.binarySearch(sorted, 0, unique, a[i]) + 1;
            int sum = 0;
            for (int idx = rank - 1; idx > 0; idx -= idx & -idx) {
                sum += bit[idx];
            }
            ans[i] = sum;
            for (int idx = rank; idx <= unique; idx += idx & -idx) {
                bit[idx]++;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(' ');
            sb.append(ans[i]);
        }
        System.out.println(sb);
    }
}
