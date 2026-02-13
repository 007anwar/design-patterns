package structural.strategy.payments;

public class Test {
    public static void main(String[] args) {
        new PaymentStrategy(new CardNumber(12121)).pay(100);
    }
}
