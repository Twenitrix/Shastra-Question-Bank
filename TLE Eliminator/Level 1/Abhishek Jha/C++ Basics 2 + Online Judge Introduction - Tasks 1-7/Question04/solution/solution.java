import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();
        int sum = scanner.nextInt();
        long count = 0;

        for (int x = 0; x <= k; x++) {
            for (int y = 0; y <= k; y++) {
                int z = sum - x - y;
                if (z >= 0 && z <= k) {
                    count++;
                }
            }
        }

        System.out.println(count);
        scanner.close();
    }
}
