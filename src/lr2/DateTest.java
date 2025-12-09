package lr2;

public class DateTest {
    public static void main(String[] args) {

        Date d = new Date(12, 25, 2024);

        d.displayDate();

        d.setMonth(1);
        d.setDay(1);
        d.setYear(2025);

        d.displayDate();
    }
}

