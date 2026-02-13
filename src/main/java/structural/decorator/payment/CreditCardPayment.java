package structural.decorator.payment;

public class CreditCardPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("processing transaction for amount "+amount+" $");
    }
}
