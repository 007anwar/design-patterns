package structural.decorator.payment;

public class FraudCheckDecorator extends PaymentDecorator{

    public FraudCheckDecorator(Payment payment) {
        super(payment);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Doing fraud checks");
        super.pay(amount);
        System.out.println("Fraud checks done");
    }
}
