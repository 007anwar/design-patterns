package structural.template;

public class CardPaymentProcessor extends PaymentProcessor {

    @Override
    protected void processTransaction(double amount) {
        System.out.println("Processing CARD payment of ₹" + amount);
    }

    @Override
    protected void audit() {
        System.out.println("Card payment audit with card network");
    }
}
