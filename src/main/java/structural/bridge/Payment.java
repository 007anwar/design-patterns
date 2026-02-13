package structural.bridge;

abstract class Payment {
    protected PaymentGateway paymentGateway;

    public Payment(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    abstract void pay(double amount);
}
