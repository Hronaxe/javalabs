package lr1;

import java.util.Scanner;
public class lr12 {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Цена одной книги: ");
            double price = sc.nextDouble();

            System.out.print("Количество книг: ");
            int count = sc.nextInt();

            System.out.print("Скидка (%): ");
            double discount = sc.nextDouble();

            double total = price * count;

            total = total - (total * discount / 100);

            System.out.println("Итоговая стоимость: " + total + "$");

            if (total > 100) {
                System.out.println("Бонус: Вы получаете подарочный купон!");
            }
        }
    }

