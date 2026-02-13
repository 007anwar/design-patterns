package structural.cor;

public class PaymentProdessor extends PaymentsHadler{
    @Override
    void handle(PaymentsRequest paymentsRequest) {
        System.out.println("making payment");
    }
}
