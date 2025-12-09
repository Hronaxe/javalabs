package lr3;

public class PiCalc {
    public static void main(String[] args) {

        double pi = 0;
        int first = -1;

        for (int i = 1; i <= 200000; i++) {

            if (i % 2 == 1)
                pi += 4.0 / (2 * i - 1);
            else
                pi -= 4.0 / (2 * i - 1);

            System.out.println(i + "\t" + pi);

            if (first == -1 && String.format("%.5f", pi).equals("3.14159"))
                first = i;
        }

        if (first != -1)
            System.out.println("Впервые 3.14159 появляется при i = " + first);
    }
}

