package structural.facade.payments;

public class FraudCheck {
    public boolean performFraudCheck(String cardNumber){
        System.out.println("Performing fraud check....");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("No fraud activities detected....");
        return true;
    }
}
