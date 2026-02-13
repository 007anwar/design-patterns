package structural.decorator.payment;

public class LoggingPaymentDecorator extends PaymentDecorator{


    public LoggingPaymentDecorator(Payment payment) {
        super(payment);
    }

    @Override
    public void pay(double amount) {
        System.out.println("doing something before");
        super.pay(amount);
        System.out.println("doing something after");
    }
}
