package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        String[] names = {"ali", "ahmed", "bassam", "sara", "noor"};
        String family1 = names[random.nextInt(names.length)];
        String family2 = random.nextBoolean()
            ? family1
            : names[random.nextInt(names.length)];
        System.out.println(names[random.nextInt(names.length)] + " " + family1);
        System.out.println(names[random.nextInt(names.length)] + " " + family2);
    }
}
