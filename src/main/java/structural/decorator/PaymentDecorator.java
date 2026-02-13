package structural.decorator;

public class PaymentDecorator implements Payment{
   Payment payment;

    public PaymentDecorator(Payment payment) {
        this.payment = payment;
    }

    @Override
    public void pay(double amount) {
    payment.pay(amount);
    }
}
