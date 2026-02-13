package structural.strategy.payments;

public class CardNumber implements Payment{
    private double cardNumber;

    public CardNumber(double cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount+"  via cardNumber "+cardNumber);
    }
}
