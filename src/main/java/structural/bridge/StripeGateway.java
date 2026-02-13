package structural.bridge;

public class StripeGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("[StripeGateway] Connecting to Stripe servers...");
        System.out.println("[StripeGateway] Converting amount to USD if needed...");
        System.out.println("[StripeGateway] Deducting amount " + amount + " securely...");
        System.out.println("[StripeGateway] Transaction completed via Stripe.");
    }
}

