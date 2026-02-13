package structural.strategyr;

public class CardService implements PaymentService{
      int cardNumber;

     CardService(int cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing transaction of amount: "+amount+" via Card for card number: "+this.cardNumber);
    }
}
