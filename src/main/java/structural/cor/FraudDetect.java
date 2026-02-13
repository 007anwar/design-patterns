package structural.cor;

public class FraudDetect extends PaymentsHadler{
    @Override
    void handle(PaymentsRequest paymentsRequest) {
        System.out.println("checking for fraud");
       paymentsHadler.handle(paymentsRequest);
    }
}
