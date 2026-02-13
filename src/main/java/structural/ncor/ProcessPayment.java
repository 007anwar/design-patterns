package structural.ncor;

public class ProcessPayment extends PaymentProcessor{
    @Override
    protected void processPayment(Payment payment) {
        callProcessor(payment);
    }
    private void callProcessor(Payment payment)
    {
        System.out.println("Processing payment");
    }

}
