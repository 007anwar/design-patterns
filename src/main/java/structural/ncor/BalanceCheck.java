package structural.ncor;

public class BalanceCheck extends PaymentProcessor{
    @Override
    protected void processPayment(Payment payment) {
        if(payment.getAmount()>getBalance(payment.getFrom()))
            System.out.println("Low balance, payment not processed");
        else{
            System.out.println("Balance check ok");
            next.processPayment(payment);
        }
    }

    protected double getBalance(Long accNo)
    {
        return 500;
    }
}
