package structural.flyweight.paymentsprocessor;

public class Test {
    public static void main(String[] args) {
        Payment payment=PaymentFactory.getPaymentMethod("MASTERCARD");
        payment.processPayment(new PaymentContext("T1",20.0,"1"));
        payment.processPayment(new PaymentContext("T2",30.0,"2"));


    }
}
