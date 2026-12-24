// Exactly K Different Values - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] a = new int[n];
        int[] sorted = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
            sorted[i] = a[i];
        }

        Arrays.sort(sorted);
        int uniq = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[uniq++] = sorted[i];
        }
        int[] comp = new int[n];
        for (int i = 0; i < n; i++) {
            comp[i] = Arrays.binarySearch(sorted, 0, uniq, a[i]);
        }

        System.out.println(atMost(comp, uniq, k) - atMost(comp, uniq, k - 1));
    }

    static long atMost(int[] a, int uniq, int k) {
        if (k <= 0) return 0;
        int[] freq = new int[uniq];
        int distinct = 0, left = 0;
        long total = 0;
        for (int right = 0; right < a.length; right++) {
            if (freq[a[right]]++ == 0) distinct++;
            while (distinct > k) {
                if (--freq[a[left]] == 0) distinct--;
                left++;
            }
            total += right - left + 1;
        }
        return total;
    }
}
