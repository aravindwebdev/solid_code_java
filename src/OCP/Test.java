package OCP;

public class Test {
    public static void main(String[] args) {
        System.out.println("Payment Processing: ");
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        CreditCard creditCard = new CreditCard();
        DebitCard debitCard = new DebitCard();
        UPI upi = new UPI();
        paymentProcessor.processPayment(upi, 1100.00);
    }
}
