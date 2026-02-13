package structural.bridge;

public class CreditCardPayment extends Payment{

    public CreditCardPayment(PaymentGateway paymentGateway) {
        super(paymentGateway);
    }

    @Override
    void pay(double amount) {
        System.out.println("[CreditCardPayment] Validating card details...");
        System.out.println("[CreditCardPayment] Checking credit limit...");
        System.out.println("[CreditCardPayment] Initiating transaction of " + amount);
        paymentGateway.processPayment(amount);
        System.out.println("[CreditCardPayment] Payment successful!\n");
    }
}
