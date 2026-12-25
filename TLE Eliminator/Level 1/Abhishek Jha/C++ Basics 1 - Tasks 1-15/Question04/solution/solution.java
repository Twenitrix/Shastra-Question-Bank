import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int testCases = scanner.nextInt();
        StringBuilder answer = new StringBuilder();

        for (int i = 0; i < testCases; i++) {
            long left = scanner.nextLong();
            long right = scanner.nextLong();
            long low = Math.min(left, right);
            long high = Math.max(left, right);
            long count = high - low + 1;
            long endpoints = low + high;
            long sum = count % 2 == 0
                ? (count / 2) * endpoints
                : count * (endpoints / 2);
            answer.append(sum).append('\n');
        }

        System.out.print(answer);
        scanner.close();
    }
}
