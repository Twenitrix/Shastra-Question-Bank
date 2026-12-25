import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long previous = 0;
        long current = 1;

        for (int position = 2; position < n; position++) {
            long next = previous + current;
            previous = current;
            current = next;
        }

        System.out.println(n == 1 ? previous : current);
        scanner.close();
    }
}
