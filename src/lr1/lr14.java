package lr1;

import java.util.Scanner;

public class lr14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int minutes = scanner.nextInt();

        int days = minutes / 1440;
        int hours = (minutes % 1440) / 60;

        System.out.println(minutes + " минут это " + days + " день и " + hours + " часов");

        if (minutes < 120) {
            System.out.println("Неплохо, но можно ещё поработать");
        } if (minutes > 120 && minutes <300) {
            System.out.println("Хороший рабочий день");
        } if (minutes > 300) {
            System.out.println("Сделай перерыв, хватит кодить!");
        }

        scanner.close();
    }
}