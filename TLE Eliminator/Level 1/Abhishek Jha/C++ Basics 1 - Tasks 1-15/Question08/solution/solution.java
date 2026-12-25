import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int minimum = Math.min(a, Math.min(b, c));
        int maximum = Math.max(a, Math.max(b, c));
        System.out.println(minimum + " " + maximum);
        scanner.close();
    }
}
