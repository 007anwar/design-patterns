package structural.facade.payments;


import java.util.Objects;

public class CardValidator {
    public boolean validateCard(String cardNumber,String expiry)
    {
        if(Objects.deepEquals(cardNumber,expiry))
            System.out.println("Card number is valid");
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
