package structural.facade;


public class CardValidator {
    public boolean validateCard(String cardNumber,String expiry)
    {
        System.out.println("validating card details....");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("card details are valid...");
        return true;
    }
}
