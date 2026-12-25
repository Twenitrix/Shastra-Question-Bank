package generator;

import java.util.Locale;
import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int thousandths = random.nextInt(999_001) + 1_000;
        System.out.println(String.format(Locale.US, "%d.%03d",
            thousandths / 1_000, thousandths % 1_000));
    }
}
