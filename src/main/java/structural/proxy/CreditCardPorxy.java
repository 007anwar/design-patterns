package structural.proxy;

public class CreditCardPorxy implements CreditCard{
    private String cardNumber;
    private boolean isCardValid;
    private RealCreditCard realCreditCard;
    public CreditCardPorxy(String cardNumber) {
        this.cardNumber=cardNumber;
        this.isCardValid=validateCard(cardNumber);
    }

    private boolean validateCard(String cardNumber) {
        return cardNumber!=null&&cardNumber.startsWith("4");
    }

    @Override
    public void makePayment(double amount) {
        if(!isCardValid) {
            System.out.println("invalid card details");
            return;
        }
      if(realCreditCard==null)
            realCreditCard=new RealCreditCard(cardNumber);
        System.out.println("Starting payment of amount "+amount+" for card "+cardNumber);
        realCreditCard.makePayment(amount);
        System.out.println("Payment completed");
    }
}
