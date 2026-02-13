package structural.cor;

public abstract class PaymentsHadler {
    protected PaymentsHadler paymentsHadler;

    public PaymentsHadler setNext(PaymentsHadler paymentsHadler) {
        this.paymentsHadler = paymentsHadler;
        return this.paymentsHadler;
    }
   abstract void handle(PaymentsRequest paymentsRequest);
}
