package lr2;

public class InvoiceTest {
    public static void main(String[] args) {

        Invoice invoice = new Invoice("A123", "Отвёртка", 5, 9.99);

        System.out.println("Номер детали: " + invoice.getPartNumber());
        System.out.println("Описание: " + invoice.getPartDescription());
        System.out.println("Количество: " + invoice.getQuantity());
        System.out.println("Цена за единицу: " + invoice.getPricePerItem());

        System.out.println("Сумма счёта: " + invoice.getInvoiceAmount());

        invoice.setQuantity(-10);
        invoice.setPricePerItem(-5.0);

        System.out.println("\nПосле установки отрицательных значений:");
        System.out.println("Количество (должно быть 0): " + invoice.getQuantity());
        System.out.println("Цена (должно быть 0.0): " + invoice.getPricePerItem());
        System.out.println("Сумма счёта: " + invoice.getInvoiceAmount());
    }
}

