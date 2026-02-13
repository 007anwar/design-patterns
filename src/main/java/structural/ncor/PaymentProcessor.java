package structural.ncor;

public abstract class PaymentProcessor {
    protected PaymentProcessor next;

    protected PaymentProcessor setNext(PaymentProcessor paymentProcessor) {
         next = paymentProcessor;
        return this;
    }

    protected abstract void processPayment(Payment payment);
}
