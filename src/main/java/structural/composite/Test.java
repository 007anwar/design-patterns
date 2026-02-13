package structural.composite;

public class Test {
    public static void main(String[] args) {
        PaymentGrout paymentGrout = new PaymentGrout();
        paymentGrout.addPayment(new SinglePayment(10));
        paymentGrout.addPayment(new SinglePayment(20));
        paymentGrout.addPayment(new SinglePayment(30));
        paymentGrout.pay();
        new SinglePayment(44).pay();

    }
}
