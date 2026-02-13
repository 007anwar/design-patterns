package structural.decorator.payment;

public class Test {
    public static void main(String[] args) {
        PaymentDecorator decorator = new FraudCheckDecorator(new LoggingPaymentDecorator(new CreditCardPayment()));
        decorator.pay(10);
    }
}
