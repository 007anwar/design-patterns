package structural.cor;

import java.util.UUID;

public class Test {
    public static void main(String[] args) {
        FraudDetect fraudDetect = new FraudDetect();
        ValidationHandler validationHandler = new ValidationHandler();
        PaymentProdessor paymentProdessor = new PaymentProdessor();
        fraudDetect.setNext(validationHandler).setNext(paymentProdessor);
        fraudDetect.handle(new PaymentsRequest(UUID.randomUUID(),false,10f,12121,2121));


    }
}
