package lr3;

import java.util.Scanner;

public class RetailCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double total = 0;

        while (true) {
            System.out.print("Номер товара (1–5, 0 для выхода): ");
            int item = sc.nextInt();

            if (item == 0)
                break;

            System.out.print("Количество: ");
            int qty = sc.nextInt();

            double price = 0;

            switch (item) {
                case 1: price = 2.98; break;
                case 2: price = 4.50; break;
                case 3: price = 9.98; break;
                case 4: price = 4.49; break;
                case 5: price = 6.87; break;
                default:
                    System.out.println("Неверный номер товара");
                    continue;
            }

            total += price * qty;
        }

        System.out.println("Общая стоимость: $" + total);
    }
}

