package structural.strategyr;

public class PaymentsProvider {
    private final PaymentService paymentService;

    public PaymentsProvider(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void pay(double amount)
    {
        paymentService.pay(amount);
    }
}
