package udemy.behavioral.chainofresponsibility.payments;

public class FraudCheck extends PaymentsHandler{
    @Override
    public boolean handle(PaymentRequest paymentRequest) {
        if(paymentRequest.isFraudDetected())
        {
            System.out.println("fraud detected aborting payment.");
            return false;
        }else {
            System.out.println("no fraud detedcted");
            return true;
        }

}

    @Override
    public void setNext(PaymentsHandler next) {
        this.next=next;
    }
}
