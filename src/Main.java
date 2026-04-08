import SRP.Invoice;

public class Main {
    public static void main(String[] args) {
        System.out.println("Test");

        Invoice invoice = new Invoice(100.00);
        invoice.generateInvoice();
    }
}