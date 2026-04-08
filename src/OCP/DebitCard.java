package OCP;

public class DebitCard implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Making amount via Debit card: "+amount );
    }
}
