package lr4;

import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        while (true) {

            int number = 1 + rnd.nextInt(1000);
            System.out.println("Угадайте число от 1 до 1000");

            while (true) {
                int guess = sc.nextInt();

                if (guess > number)
                    System.out.println("Слишком большое. Попробуйте снова.");
                else if (guess < number)
                    System.out.println("Слишком маленькое. Попробуйте снова.");
                else {
                    System.out.println("Поздравляем! Вы угадали число!");
                    break;
                }
            }

            System.out.println("Сыграть снова? (да/нет)");
            String ans = sc.next();

            if (!ans.equalsIgnoreCase("да"))
                break;
        }
    }
}

