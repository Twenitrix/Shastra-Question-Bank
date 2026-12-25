import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        char operator = scanner.next().charAt(0);
        int b = scanner.nextInt();

        boolean correct = operator == '<' ? a < b
            : operator == '>' ? a > b
            : a == b;
        System.out.println(correct ? "Right" : "Wrong");
        scanner.close();
    }
}
