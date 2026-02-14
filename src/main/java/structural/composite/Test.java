package structural.composite;

public class Test {
    public static void main(String[] args) {
        PaymentGroup paymentGroup = new PaymentGroup();
        paymentGroup.addPayment(new SinglePayment(10));
        paymentGroup.addPayment(new SinglePayment(20));
        paymentGroup.addPayment(new SinglePayment(30));
        paymentGroup.pay();
        new SinglePayment(44).pay();

    }
}
