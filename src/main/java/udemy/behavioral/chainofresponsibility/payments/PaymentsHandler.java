package udemy.behavioral.chainofresponsibility.payments;

public abstract class PaymentsHandler {
    protected PaymentsHandler next;
    public abstract void setNext(PaymentsHandler next);

    public void handlePayment(PaymentRequest paymentRequest){
        if(handle(paymentRequest) && this.next!=null)
        {
            next.handlePayment(paymentRequest);
        }
    }




    public abstract boolean handle(PaymentRequest paymentRequest);
}
