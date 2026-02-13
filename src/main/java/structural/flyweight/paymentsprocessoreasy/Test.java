package structural.flyweight.paymentsprocessoreasy;

public class Test {
    public static void main(String[] args) {
        PaymentProcessor mastercard = new PaymentProcessor(CardFactory.getCard("MASTERCARD"));
        mastercard.pay("1",100d);
    }
}
