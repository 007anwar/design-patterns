package structural.cor;

public class ValidationHandler extends PaymentsHadler{
    @Override
    void handle(PaymentsRequest paymentsRequest) {
        System.out.println("validating request");
        paymentsHadler.handle(paymentsRequest);
    }
}
