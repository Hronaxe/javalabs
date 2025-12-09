package lr3;

public class Fact {
    public static void main(String[] args) {

        System.out.println("n\t n!");

        long fact = 1;

        for (int n = 1; n <= 20; n++) {
            fact *= n;
            System.out.println(n + "\t " + fact);
        }
    }
}

