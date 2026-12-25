import java.util.Arrays;
import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] values = {
            scanner.nextInt(),
            scanner.nextInt(),
            scanner.nextInt()
        };
        int[] sorted = values.clone();
        Arrays.sort(sorted);

        for (int value : sorted) {
            System.out.println(value);
        }
        System.out.println();
        for (int value : values) {
            System.out.println(value);
        }

        scanner.close();
    }
}
