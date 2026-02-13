package udemy.behavioral.chainofresponsibility.payments;

public class AuthenticationHandler extends PaymentsHandler{
    @Override
    public boolean handle(PaymentRequest paymentRequest) {
        if(paymentRequest.getIsAuthenticated())
        {
            System.out.println("User is authenticated....");
            return true;
        }else {
            System.out.println("User not authenticated");
            return false;
        }
    }

    @Override
    public void setNext(PaymentsHandler next) {
        this.next=next;
    }
}
