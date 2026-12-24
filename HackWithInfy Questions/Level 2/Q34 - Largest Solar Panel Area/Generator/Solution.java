// Largest Solar Panel Area - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[] h = new int[m];
        int[] stack = new int[m + 1];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            String row = scanner.next();
            for (int j = 0; j < m; j++) {
                h[j] = (row.charAt(j) == '1') ? h[j] + 1 : 0;
            }
            int top = -1;
            for (int j = 0; j <= m; j++) {
                int curH = (j == m) ? 0 : h[j];
                while (top >= 0 && h[stack[top]] >= curH) {
                    int height = h[stack[top--]];
                    int width = (top >= 0) ? (j - stack[top] - 1) : j;
                    int area = height * width;
                    if (area > maxArea) maxArea = area;
                }
                stack[++top] = j;
            }
        }
        System.out.println(maxArea);
    }
}
