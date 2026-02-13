package structural.bridge;

public class PayPal implements PaymentGateway{
    @Override
    public void processPayment(double amount) {
        System.out.println("[PayPalGateway] Connecting to PayPal servers...");
        System.out.println("[PayPalGateway] Converting amount to USD if needed...");
        System.out.println("[PayPalGateway] Deducting amount " + amount + " securely...");
        System.out.println("[PayPalGateway] Transaction completed via PayPal.");

    }
}
