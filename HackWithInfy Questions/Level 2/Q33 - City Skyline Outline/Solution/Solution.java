// City Skyline Outline - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        int[][] events = new int[2 * n][2];
        for (int i = 0; i < n; i++) {
            int l = scanner.nextInt();
            int r = scanner.nextInt();
            int h = scanner.nextInt();
            events[2 * i][0] = l;
            events[2 * i][1] = h;      // start event (+h)
            events[2 * i + 1][0] = r;
            events[2 * i + 1][1] = -h; // end event (-h)
        }

        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));

        TreeMap<Integer, Integer> active = new TreeMap<>();
        active.put(0, 1);
        int prevMax = 0;

        List<int[]> res = new ArrayList<>();
        int i = 0;
        while (i < 2 * n) {
            int x = events[i][0];
            while (i < 2 * n && events[i][0] == x) {
                int h = events[i][1];
                if (h > 0) {
                    active.put(h, active.getOrDefault(h, 0) + 1);
                } else {
                    int val = -h;
                    int cnt = active.get(val);
                    if (cnt == 1) active.remove(val);
                    else active.put(val, cnt - 1);
                }
                i++;
            }
            int curMax = active.lastKey();
            if (curMax != prevMax) {
                res.add(new int[]{x, curMax});
                prevMax = curMax;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(res.size()).append('\n');
        for (int[] pt : res) {
            sb.append(pt[0]).append(' ').append(pt[1]).append('\n');
        }
        System.out.print(sb);
    }
}
