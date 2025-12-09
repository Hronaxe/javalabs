package lr4;

import java.util.Random;

public class DiceSimulation {
    public static void main(String[] args) {

        Random rnd = new Random();
        int[] freq = new int[13];

        for (int i = 0; i < 36000000; i++) {
            int d1 = 1 + rnd.nextInt(6);
            int d2 = 1 + rnd.nextInt(6);
            int sum = d1 + d2;
            freq[sum]++;
        }

        System.out.println("Сумма\tЧастота");
        for (int s = 2; s <= 12; s++) {
            System.out.println(s + "\t" + freq[s]);
        }
    }
}

