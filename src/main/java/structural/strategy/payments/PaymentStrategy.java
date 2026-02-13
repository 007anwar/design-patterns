package structural.strategy.payments;

public class PaymentStrategy implements Payment{
    Payment payment;

    public PaymentStrategy(Payment payment) {
        this.payment = payment;
    }

    @Override
    public void pay(double amount) {
        payment.pay(amount);
    }
}
