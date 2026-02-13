package structural.flyweight.paymentsprocessoreasy;

public class PaymentProcessor implements Payment {

    CreditCard creditCard;

    public PaymentProcessor(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

    @Override
    public void pay(String id, Double amount) {
        System.out.println("id :"+id+" amount :"+amount+" card :"+creditCard.getProvider());
    }
}
