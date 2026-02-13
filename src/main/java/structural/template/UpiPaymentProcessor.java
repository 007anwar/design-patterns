package structural.template;

public class UpiPaymentProcessor extends PaymentProcessor {

    @Override
    protected void processTransaction(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount);
    }
}
