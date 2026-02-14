package structural.facade.payments;

public class PaymentProcessor {
    public String debit(String cardNumber,double amount)
    {
        System.out.println("Processing payment....");
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Payments processing done...");
        return "TNX783278";
    }
}
