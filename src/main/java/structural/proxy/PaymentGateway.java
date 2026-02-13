package structural.proxy;

public class PaymentGateway {
    public static void main(String[] args) {
        CreditCard creditCard=new CreditCardPorxy("4111211111111");
        creditCard.makePayment(30);
    }
}
