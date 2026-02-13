package structural.decorator;

public class CardPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("Processing payment of $"+amount);
    }
}
