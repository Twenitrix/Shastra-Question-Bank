import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        long m = scanner.nextLong();
        long a = scanner.nextLong();
        long rows = (n + a - 1) / a;
        long columns = (m + a - 1) / a;
        System.out.println(rows * columns);
        scanner.close();
    }
}
