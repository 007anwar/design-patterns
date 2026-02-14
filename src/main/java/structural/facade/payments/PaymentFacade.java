package structural.facade.payments;

public class PaymentFacade {
    private CardValidator cardValidator;
    private FraudCheck fraudCheck;
    private PaymentProcessor paymentProcessor;
    private NotificationService notificationService;

    public PaymentFacade() {
        this.cardValidator = new CardValidator();
        this.fraudCheck = new FraudCheck();
        this.paymentProcessor = new PaymentProcessor();
        this.notificationService = new NotificationService();
    }

    public void processPayments(String carNumber,String email,double amount,String expiry)
    {
        System.out.println("________________________PAYMENTS PROCESSING STARTED________________");
        if(!cardValidator.validateCard(carNumber,expiry))
        {
            System.out.println("Payment failed invalid cardNumber");
            return;
        }

        if(!fraudCheck.performFraudCheck(carNumber))
        {
            System.out.println("Fraud detected....");
            return;
        }

        String tnxId = paymentProcessor.debit(carNumber, amount);
        notificationService.notifyUser(email,tnxId);

        System.out.println("________________________PAYMENTS PROCESSED SUCCESSFULLY ________________");
    }

}
