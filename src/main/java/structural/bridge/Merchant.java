package structural.bridge;

public class Merchant {
    public static void main(String[] args) {
        new CreditCardPayment(new PayPal()).pay(100);
        new CreditCardPayment(new StripeGateway()).pay(100);
    }
}
