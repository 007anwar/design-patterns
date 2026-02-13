package structural.template;

public class PaymentApp {
    public static void main(String[] args) {

        PaymentProcessor cardPayment = new CardPaymentProcessor();
        cardPayment.processPayment(1000);

        System.out.println("-----");

        PaymentProcessor upiPayment = new UpiPaymentProcessor();
        upiPayment.processPayment(500);
    }
}
