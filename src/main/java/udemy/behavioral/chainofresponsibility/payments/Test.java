package udemy.behavioral.chainofresponsibility.payments;

public class Test {
    public static void main(String[] args) {
        PaymentsHandler allHandlers = getAllHandlers();
        allHandlers.handlePayment(new PaymentRequest(200,true,false));
    }

    public static PaymentsHandler getAllHandlers()
    {
        PaymentProceesor paymentProceesor = new PaymentProceesor();
        AuthenticationHandler authenticationHandler = new AuthenticationHandler();
        FraudCheck fraudCheck = new FraudCheck();
        authenticationHandler.setNext(paymentProceesor);
        fraudCheck.setNext(authenticationHandler);
        return fraudCheck;
    }
}
