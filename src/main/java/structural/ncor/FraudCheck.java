package structural.ncor;

public class FraudCheck extends PaymentProcessor{
    @Override
    protected void processPayment(Payment payment) {
        if(isFraud(payment))
            System.out.println("Fraud detected, payment not processed");
        else {
            System.out.println("No fraud detected");
            next.processPayment(payment);
        }
    }
    private boolean isFraud(Payment payment)
    {
        return false;
    }

}
