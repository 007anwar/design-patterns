package structural.facade.payments;

public class PaymentsClient {
    public static void main(String[] args) {
        new PaymentFacade().processPayments("7889328027131289","test@test.com",300,"10-10-30");
    }
}
