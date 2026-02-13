package udemy.behavioral.chainofresponsibility.payments;

public class PaymentProceesor extends PaymentsHandler{
    @Override
    public void setNext(PaymentsHandler next) {
        this.next=next;
    }

    @Override
    public boolean handle(PaymentRequest paymentRequest) {
        if(paymentRequest.getBalance()<5000)
        {
            System.out.println("Processing payment for amount "+paymentRequest.getBalance());
            return true;
        }else {
            System.out.println("Balance below transaction value");
            return false;
        }
    }
}
