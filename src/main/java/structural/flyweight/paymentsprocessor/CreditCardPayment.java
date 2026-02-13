package structural.flyweight.paymentsprocessor;

public class CreditCardPayment implements Payment{
    private final String provider;
    private final String methodType;

    public CreditCardPayment(String provider, String methodType) {
        this.provider = provider;
        this.methodType = methodType;
    }

    public CreditCardPayment(String provider) {
        this.provider = provider;
        this.methodType = "CC";
    }

    @Override
    public void processPayment(PaymentContext context) {
        System.out.println("Processing " + methodType + " payment with " + provider +
                " | Txn: " + context.getTransactionId() +
                " | Amount: " + context.getAmount() +
                " | Customer: " + context.getCustomerId());
    }
}
