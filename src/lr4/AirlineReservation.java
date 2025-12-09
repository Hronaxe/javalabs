package lr4;
import java.util.Scanner;

public class AirlineReservation {
    public static void main(String[] args) {

        boolean[] seats = new boolean[10];
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Введите 1 для бизнес-класса");
            System.out.println("Введите 2 для эконом-класса");
            int choice = sc.nextInt();

            if (choice == 1) {
                int seat = assign(seats, 0, 4);
                if (seat != -1) {
                    System.out.println("Ваше место в бизнес-классе: " + (seat + 1));
                } else {
                    System.out.println("Бизнес-класс заполнен. Место в эконом-классе? (да/нет)");
                    String ans = sc.next();
                    if (ans.equalsIgnoreCase("да")) {
                        int econSeat = assign(seats, 5, 9);
                        if (econSeat != -1)
                            System.out.println("Ваше место в эконом-классе: " + (econSeat + 1));
                        else
                            System.out.println("Следующий рейс отправляется через 3 часа");
                    } else {
                        System.out.println("Следующий рейс отправляется через 3 часа");
                    }
                }
            }

            else if (choice == 2) {
                int seat = assign(seats, 5, 9);
                if (seat != -1) {
                    System.out.println("Ваше место в эконом-классе: " + (seat + 1));
                } else {
                    System.out.println("Эконом-класс заполнен. Место в бизнес-классе? (yes/no)");
                    String ans = sc.next();
                    if (ans.equalsIgnoreCase("yes")) {
                        int bizSeat = assign(seats, 0, 4);
                        if (bizSeat != -1)
                            System.out.println("Ваше место в бизнес-классе: " + (bizSeat + 1));
                        else
                            System.out.println("Следующий рейс отправляется через 3 часа");
                    } else {
                        System.out.println("Следующий рейс отправляется через 3 часа");
                    }
                }
            }

            boolean full = true;
            for (boolean b : seats) if (!b) full = false;
            if (full) {
                System.out.println("Все места заняты. Следующий рейс через 3 часа.");
                break;
            }
        }
    }

    static int assign(boolean[] arr, int start, int end) {
        for (int i = start; i <= end; i++) {
            if (!arr[i]) {
                arr[i] = true;
                return i;
            }
        }
        return -1;
    }
}
