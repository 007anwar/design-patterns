package structural.proxy;

public class RealCreditCard implements CreditCard{
    private String cardNumber;

    public RealCreditCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Payment of amount "+amount+"done using credit card with number "+cardNumber);
    }
}
