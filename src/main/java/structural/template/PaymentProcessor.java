package structural.template;

public abstract class PaymentProcessor {

    // TEMPLATE METHOD (must be final)
    public final void processPayment(double amount) {
        validatePayment(amount);
        authenticate();
        processTransaction(amount);   // variable step
        sendNotification();
        audit();
    }

    protected void validatePayment(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid payment amount");
        }
        System.out.println("Payment validated");
    }

    protected void authenticate() {
        System.out.println("User authenticated");
    }

    // ABSTRACT METHOD (must be implemented by subclasses)
    protected abstract void processTransaction(double amount);

    protected void sendNotification() {
        System.out.println("Payment notification sent");
    }

    // HOOK METHOD (optional override)
    protected void audit() {
        System.out.println("Default audit log created");
    }
}
