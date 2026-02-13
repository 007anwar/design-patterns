package structural.flyweight.paymentsprocessor;

public class PaymentContext {
    private final String transactionId;
    private final double amount;
    private final String customerId;

    public PaymentContext(String transactionId, double amount, String customerId) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.customerId = customerId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public String getCustomerId() {
        return customerId;
    }
}
